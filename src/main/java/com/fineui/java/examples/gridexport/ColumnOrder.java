package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.PAGE_SIZE;
import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.requestedColumns;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/column-order")
public final class ColumnOrder extends ExcelExamplePage {
    @Override
    protected List<Map<String, Object>> visibleRows() {
        return orderRows(PAGE_SIZE);
    }

    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                textColumn("OrderNo"),
                textColumn("CustomerName"),
                amountColumn("订单金额"),
                dateColumn()));
        var exportColumns = profile.resolve(requestedColumns(request));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
