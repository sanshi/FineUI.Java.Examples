package com.fineui.java.examples.gridexport;

import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelExportPlan;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class ExcelExampleData {
    static final int PAGE_SIZE = 20;

    private ExcelExampleData() {}

    public static String title(String key) {
        return switch (key) {
            case "Name" -> "姓名";
            case "OrderNo" -> "订单编号";
            case "CustomerName" -> "客户名称";
            case "Amount" -> "订单金额";
            case "CreatedAt" -> "下单日期";
            case "Phone" -> "联系电话";
            case "Status" -> "状态";
            case "Approved" -> "已审核";
            case "ApprovalText" -> "审核标记";
            case "Picture" -> "分组图片";
            default -> throw new IllegalArgumentException("未登记的列。");
        };
    }

    public static int fullOrderCount(String customer) {
        return "C002".equals(customer) ? 12 : 45;
    }

    static List<Map<String, Object>> orderRows() {
        return orderRows(5);
    }

    static List<Map<String, Object>> orderRows(int count) {
        return orderRows("C001", count, 2);
    }

    static List<Map<String, Object>> orderRows(String customer, int count, int tiedAmounts) {
        boolean otherCustomer = customer.equals("C002");
        int offset = otherCustomer ? 100 : 0;
        String customerName = otherCustomer ? "星河科技" : "晨光商贸";
        List<Map<String, Object>> result = new ArrayList<>();
        for (int index = 1; index <= count; index++) {
            boolean approved = index % 2 == 0;

            // 同一份脱敏数据用于展示与导出，例如 13812345678 在此处变为 138****5678。
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("Id", offset + index);
            row.put("OrderNo", index == 2 && offset == 0 ? "12345678901234567890"
                    : String.format(Locale.ROOT, "%06d", 1024 + offset + index));
            row.put("CustomerName", customerName);
            row.put("Phone", maskPhone("13812345678"));
            row.put("Amount", index <= tiedAmounts ? new BigDecimal("1280.50") : BigDecimal.valueOf(index * 100L));
            row.put("CreatedAt", LocalDateTime.of(2026, 11, 13, 0, 0).plusDays(index));
            row.put("Status", approved ? "已完成" : "待审批");
            row.put("Approved", approved);
            row.put("ApprovalText", approved ? "√" : "×");
            result.add(row);
        }
        return result;
    }

    public static List<Map<String, Object>> page(List<Map<String, Object>> rows, int page) {
        int start = Math.min(rows.size(), page * PAGE_SIZE);
        return rows.subList(start, Math.min(rows.size(), start + PAGE_SIZE));
    }

    // 固定列从后台列定义取标识和顺序。例如编号列声明在金额列前，工作簿就先写编号。
    static <T> ExcelExportPlan<T> resolveFixedColumns(List<ExcelColumn<T>> columns) {
        return new ExcelProfile<>(columns).resolve(columns.stream().map(ExcelColumn::id).toList());
    }

    // 同名字段按浏览器提交的顺序读取。例如先提交 Amount 再提交 OrderNo 时，金额列排在前面。
    static List<String> requestedColumns(HttpServletRequest request) {
        String[] values = request.getParameterValues("ColumnIds");
        return values == null ? List.of() : List.of(values);
    }

    private static String maskPhone(String phone) {
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }

    static ExcelColumn<Map<String, Object>> textColumn(String key) {
        return ExcelColumn.text(key, title(key), row -> (String) row.get(key));
    }

    static ExcelColumn<Map<String, Object>> amountColumn(String header) {
        return ExcelColumn.number("Amount", header, row -> (BigDecimal) row.get("Amount"), "#,##0.00");
    }

    static ExcelColumn<Map<String, Object>> dateColumn() {
        return ExcelColumn.date("CreatedAt", "下单日期", row -> (LocalDateTime) row.get("CreatedAt"));
    }
}
