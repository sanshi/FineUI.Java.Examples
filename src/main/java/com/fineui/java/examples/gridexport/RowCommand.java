package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.customerColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderNoColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@FineUIPage("grid-export/row-command")
public final class RowCommand extends ExcelExamplePage {
    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var exportColumns = resolveFixedColumns(List.of(
                orderNoColumn(),
                customerColumn(),
                amountColumn()));

        // 点击第二行会提交 2，后台只在本页的数据范围内查找这条记录。
        int rowId = Integer.parseInt(request.getParameter("rowId"));
        if (rowId <= 0) {
            throw new IllegalArgumentException("请指定要导出的行。");
        }
        var rows = orderRows().stream()
                .filter(row -> row.getId() == rowId)
                .toList();
        if (rows.isEmpty()) {
            ExcelDownloadController.problem(response, 404, "找不到可导出的记录。");
            return;
        }

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
