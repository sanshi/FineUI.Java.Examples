package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.PAGE_SIZE;
import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.customerColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderNoColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.requestedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportColumns;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@FineUIPage("grid-export/column-order")
public final class ColumnOrder extends ExcelExamplePage {
    @Override
    protected List<DemoOrder> visibleRows() {
        return orderRows(PAGE_SIZE);
    }

    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        List<ExcelColumn<DemoOrder>> allowedColumns = List.of(
                orderNoColumn(),
                customerColumn(),
                amountColumn(),
                dateColumn());
        var exportColumns = ExcelExportColumns.select(allowedColumns, requestedColumns(request));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
