package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.customerColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderNoColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@FineUIPage("grid-export/basic-poi")
public final class BasicPoi extends ExcelExamplePage {
    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var exportColumns = resolveFixedColumns(List.of(
                orderNoColumn(),
                customerColumn(),
                amountColumn(),
                dateColumn()));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
