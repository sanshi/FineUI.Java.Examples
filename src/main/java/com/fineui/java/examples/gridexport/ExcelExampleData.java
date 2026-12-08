package com.fineui.java.examples.gridexport;

import com.fineui.java.exporting.ExcelColumn;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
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

    public static List<Map<String, Object>> orderRows(String customer, String sort, int count) {
        return orderRows(customer, sort, count, 2);
    }

    public static List<Map<String, Object>> orderRows(String customer, String sort, int count,
                                                       int tiedAmounts) {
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
        if (sort.equals("amount")) {
            result.sort(Comparator.<Map<String, Object>, BigDecimal>comparing(row -> (BigDecimal) row.get("Amount"),
                    Comparator.reverseOrder()).thenComparingInt(row -> (int) row.get("Id")));
        }
        return result;
    }

    public static List<Map<String, Object>> page(List<Map<String, Object>> rows, int page) {
        int start = Math.min(rows.size(), page * PAGE_SIZE);
        return rows.subList(start, Math.min(rows.size(), start + PAGE_SIZE));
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
