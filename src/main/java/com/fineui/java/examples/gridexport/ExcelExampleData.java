package com.fineui.java.examples.gridexport;

import com.fineui.java.binding.Display;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelExportColumns;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExcelExampleData {
    static final int PAGE_SIZE = 20;

    private ExcelExampleData() {}

    public static int fullOrderCount(String customer) {
        return "C002".equals(customer) ? 12 : 45;
    }

    static List<DemoOrder> orderRows() {
        return orderRows(5);
    }

    static List<DemoOrder> orderRows(int count) {
        return orderRows("C001", count, 2);
    }

    static List<DemoOrder> orderRows(String customer, int count, int tiedAmounts) {
        boolean otherCustomer = customer.equals("C002");
        int offset = otherCustomer ? 100 : 0;
        String customerName = otherCustomer ? "星河科技" : "晨光商贸";
        List<DemoOrder> result = new ArrayList<>();
        for (int index = 1; index <= count; index++) {
            boolean approved = index % 2 == 0;

            // 展示和导出一起使用脱敏号码，例如 13812345678 在这里变为 138****5678。
            String orderNo = index == 2 && offset == 0 ? "12345678901234567890"
                    : String.format(Locale.ROOT, "%06d", 1024 + offset + index);
            BigDecimal amount = index <= tiedAmounts ? new BigDecimal("1280.50") : BigDecimal.valueOf(index * 100L);
            result.add(new DemoOrder(offset + index, orderNo, customerName, maskPhone("13812345678"),
                    amount, LocalDateTime.of(2026, 11, 13, 0, 0).plusDays(index), approved));
        }
        return result;
    }

    public static List<DemoOrder> page(List<DemoOrder> rows, int page) {
        int start = Math.min(rows.size(), page * PAGE_SIZE);
        return rows.subList(start, Math.min(rows.size(), start + PAGE_SIZE));
    }

    // 固定列从后台列定义取标识和顺序。例如编号列声明在金额列前，工作簿就先写编号。
    static <T> ExcelExportColumns<T> resolveFixedColumns(List<ExcelColumn<T>> columns) {
        return new ExcelProfile<>(columns).resolveColumns(columns.stream().map(ExcelColumn::id).toList());
    }

    // 同名字段按浏览器提交的顺序读取。例如先提交 Amount 再提交 OrderNo 时，金额列排在前面。
    static List<String> requestedColumns(HttpServletRequest request) {
        String[] values = request.getParameterValues("ColumnIds");
        return values == null ? List.of() : List.of(values);
    }

    private static String maskPhone(String phone) {
        return phone.substring(0, 3) + "****" + phone.substring(phone.length() - 4);
    }

    static ExcelColumn<DemoOrder> orderNoColumn() {
        String propertyName = "orderNo";
        return ExcelColumn.text("OrderNo", displayName(propertyName), DemoOrder::getOrderNo);
    }

    static ExcelColumn<DemoOrder> customerColumn() {
        String propertyName = "customerName";
        return ExcelColumn.text("CustomerName", displayName(propertyName), DemoOrder::getCustomerName);
    }

    static ExcelColumn<DemoOrder> phoneColumn() {
        String propertyName = "phone";
        return ExcelColumn.text("Phone", displayName(propertyName), DemoOrder::getPhone);
    }

    static ExcelColumn<DemoOrder> amountColumn() {
        String propertyName = "amount";
        return ExcelColumn.number("Amount", displayName(propertyName), DemoOrder::getAmount, "#,##0.00");
    }

    static ExcelColumn<DemoOrder> dateColumn() {
        String propertyName = "createdAt";
        return ExcelColumn.date("CreatedAt", displayName(propertyName), DemoOrder::getCreatedAt);
    }

    // 参数是 JavaBean 属性名，例如 orderNo 对应 getOrderNo。页面提交的列 ID 仍用 OrderNo。
    static String displayName(String propertyName) {
        String getter = "get" + Character.toUpperCase(propertyName.charAt(0)) + propertyName.substring(1);
        try {
            Display display = DemoOrder.class.getMethod(getter).getAnnotation(Display.class);
            return display == null || display.name().isBlank() ? propertyName : display.name();
        } catch (NoSuchMethodException error) {
            throw new IllegalArgumentException("找不到订单属性 " + propertyName, error);
        }
    }
}
