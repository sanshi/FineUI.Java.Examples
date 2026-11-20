package com.fineui.java.examples.gridexport;

import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelHeaderGroup;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class ExcelExampleData {
    static final int PAGE_SIZE = 20;
    static final Set<String> SCENARIOS = Set.of(
            "BasicPoi", "BasicFastExcel", "EngineComparison", "TextIdentifiers", "NumbersAndDates",
            "ValueConversion", "CurrentPageAndAll", "QueryAndSort", "ColumnOrder", "ColumnVisibility",
            "SelectColumns", "ColumnTitles", "Privacy", "ColumnPermissions", "NativeInputs", "EditedRows",
            "RowCommand", "RowDoubleClick", "GroupHeaders", "Images", "StudentGroupHeaders", "StudentImages", "EmptyValues", "ExistingFile",
            "ExportLimits", "SafeText", "Cancellation", "RowNumbers", "MapRows");
    private static final Set<String> PAGED = Set.of("CurrentPageAndAll", "ColumnOrder", "ColumnVisibility",
            "SelectColumns", "QueryAndSort", "Privacy", "RowNumbers");
    private static final ExcelHeaderGroup SCORES = new ExcelHeaderGroup("Scores", "成绩");
    private static final ExcelHeaderGroup DETAILS = new ExcelHeaderGroup("Details", "单科");

    private ExcelExampleData() {}

    public static String title(String key, String variant) {
        return switch (key) {
            case "Name" -> "姓名";
            case "OrderNo" -> "订单编号";
            case "CustomerName" -> "客户名称";
            case "Amount" -> variant.equals("tax") ? "含税金额" : "订单金额";
            case "CreatedAt" -> "下单日期";
            case "Phone" -> "联系电话";
            case "Status" -> "状态";
            case "Approved" -> "已审核";
            case "ApprovalText" -> "审核标记";
            case "Quantity" -> "数量";
            case "Sequence" -> "序号";
            case "Picture" -> "分组图片";
            case "Note" -> "公式样式文字";
            case "Department" -> "特殊文字";
            default -> throw new IllegalArgumentException("未登记的列。");
        };
    }

    public static List<Map<String, Object>> query(String scenario, String customer, String sort, String variant) {
        if (scenario.equals("MapRows")) {
            if (variant.equals("empty")) {
                return List.of();
            }
            return List.of(Map.of("Id", 1, "Name", "陈晨", "Amount", new BigDecimal("1280.50"),
                    "CreatedAt", LocalDateTime.of(2026, 11, 14, 0, 0), "InternalMemo", "机密备注 99001"));
        }
        if (scenario.equals("EmptyValues") && variant.equals("empty")) {
            return List.of();
        }

        boolean otherCustomer = customer.equals("C002");
        int count = PAGED.contains(scenario) ? (otherCustomer ? 12 : 45) : 5;
        int offset = otherCustomer ? 100 : 0;
        String customerName = otherCustomer ? "星河科技" : "晨光商贸";
        int tied = scenario.equals("QueryAndSort") ? 3 : 2;
        List<Map<String, Object>> result = new ArrayList<>();
        for (int index = 1; index <= count; index++) {
            boolean approved = index % 2 == 0;
            if (scenario.equals("QueryAndSort") && approved) {
                continue;
            }

            // 页面和文件使用同一份脱敏投影，完整号码不交给浏览器。
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("Id", offset + index);
            row.put("OrderNo", index == 2 && offset == 0 ? "12345678901234567890"
                    : String.format(Locale.ROOT, "%06d", 1024 + offset + index));
            row.put("CustomerName", customerName);
            row.put("Phone", maskPhone("13812345678"));
            row.put("Amount", scenario.equals("EmptyValues") && index == 1 ? null
                    : index <= tied ? new BigDecimal("1280.50") : BigDecimal.valueOf(index * 100L));
            row.put("CreatedAt", scenario.equals("EmptyValues") && index == 2 ? null
                    : LocalDateTime.of(2026, 11, 13, 0, 0).plusDays(index));
            row.put("Status", approved ? "已完成" : "待审批");
            row.put("Approved", approved);
            row.put("ApprovalText", approved ? "√" : "×");
            row.put("Quantity", 2);
            row.put("Note", index == 1 ? "=1+1" : "'原样文本");
            row.put("Department", index == 1 ? "A&B<部门>" : "_x0041_");
            result.add(row);
        }
        if (sort.equals("amount")) {
            result.sort(Comparator.<Map<String, Object>, BigDecimal>comparing(row -> (BigDecimal) row.get("Amount"),
                    Comparator.nullsLast(Comparator.reverseOrder())).thenComparingInt(row -> (int) row.get("Id")));
        }
        return result;
    }

    public static List<Map<String, Object>> page(List<Map<String, Object>> rows, int page) {
        int start = Math.min(rows.size(), page * PAGE_SIZE);
        return rows.subList(start, Math.min(rows.size(), start + PAGE_SIZE));
    }

    public static void numberRows(List<Map<String, Object>> rows, int start) {
        for (int index = 0; index < rows.size(); index++) {
            rows.get(index).put("Sequence", start + index + 1);
        }
    }

    private static String maskPhone(String phone) {
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }

    public static List<ExcelColumn<Map<String, Object>>> rules(String scenario, String variant, byte[] picture) {
        var order = text("OrderNo", variant);
        var customer = text("CustomerName", variant);
        var phone = text("Phone", variant);
        var amount = ExcelColumn.<Map<String, Object>>number("Amount", title("Amount", variant),
                row -> (BigDecimal) row.get("Amount"), "#,##0.00");
        var date = ExcelColumn.<Map<String, Object>>date("CreatedAt", title("CreatedAt", variant),
                row -> (LocalDateTime) row.get("CreatedAt"));

        return switch (scenario) {
            case "QueryAndSort" -> List.of(order, customer, amount, text("Status", variant));
            case "TextIdentifiers" -> List.of(order);
            case "NumbersAndDates", "EmptyValues" -> List.of(amount, date);
            case "ValueConversion" -> List.of(text("Status", variant),
                    ExcelColumn.bool("Approved", title("Approved", variant), row -> (Boolean) row.get("Approved")),
                    text("ApprovalText", variant));
            case "Privacy", "ColumnVisibility" -> List.of(order, phone, amount);
            case "NativeInputs" -> List.of(order, ExcelColumn.number("Quantity", title("Quantity", variant),
                    row -> BigDecimal.valueOf(((Number) row.get("Quantity")).longValue()), null));
            case "EditedRows" -> List.of(order, amount);
            case "GroupHeaders" -> List.of(order,
                    ExcelColumn.number("Chinese", "语文", row -> BigDecimal.valueOf(91), null, SCORES, DETAILS),
                    ExcelColumn.number("Math", "数学", row -> BigDecimal.valueOf(89), null, SCORES, DETAILS),
                    ExcelColumn.number("Total", "总分", row -> BigDecimal.valueOf(180), null, SCORES));
            case "Images" -> List.of(order, ExcelColumn.picture("Picture", title("Picture", variant), row -> picture));
            case "SafeText" -> List.of(text("Note", variant), text("Department", variant));
            case "RowNumbers" -> List.of(ExcelColumn.number("Sequence", title("Sequence", variant),
                    row -> BigDecimal.valueOf((int) row.get("Sequence")), null), order);
            case "MapRows" -> List.of(text("Name", variant), amount, date);
            default -> List.of(order, customer, amount, date);
        };
    }

    private static ExcelColumn<Map<String, Object>> text(String key, String variant) {
        return ExcelColumn.text(key, title(key, variant), row -> (String) row.get(key));
    }
}
