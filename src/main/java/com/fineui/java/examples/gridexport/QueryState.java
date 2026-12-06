package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.customerColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.displayName;
import static com.fineui.java.examples.gridexport.ExcelExampleData.fullOrderCount;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderNoColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

@FineUIPage("grid-export/query-state")
public final class QueryState extends ExcelExamplePage {
    public String getCustomer() {
        return "C002".equals(request().getParameter("customer")) ? "C002" : "C001";
    }

    @Override
    protected List<DemoOrder> visibleRows() {
        return page(readOrders(getCustomer()), 0);
    }

    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String customer = request.getParameter("customer");
        if (!"C001".equals(customer) && !"C002".equals(customer)) {
            throw new IllegalArgumentException("请选择要导出的客户。");
        }

        var exportColumns = resolveFixedColumns(List.of(
                orderNoColumn(),
                customerColumn(),
                amountColumn(),
                ExcelColumn.text("Status", displayName("status"), DemoOrder::getStatus)));

        var rows = readOrders(customer);

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }

    private static List<DemoOrder> readOrders(String customer) {
        // 同金额按编号排序，使列表和下载保持一致。例如两条 1280.50 元的记录按 ID 从小到大排列。
        var byAmountDescending = Comparator.comparing(DemoOrder::getAmount, Comparator.reverseOrder());
        return orderRows(customer, fullOrderCount(customer), 3).stream()
                .filter(row -> "待审批".equals(row.getStatus()))
                .sorted(byAmountDescending.thenComparingInt(DemoOrder::getId))
                .toList();
    }
}
