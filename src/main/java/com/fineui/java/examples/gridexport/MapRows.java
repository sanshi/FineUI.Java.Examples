package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/map-rows")
public final class MapRows extends ExcelExamplePage {
    @Override
    protected List<Map<String, Object>> visibleRows() {
        return List.of(Map.<String, Object>of("Id", 1, "Name", "陈晨", "Amount", new BigDecimal("1280.50"),
                "CreatedAt", LocalDateTime.of(2026, 11, 14, 0, 0), "InternalMemo", "机密备注 99001"));
    }

    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var exportColumns = resolveFixedColumns(List.of(
                textColumn("Name"),
                amountColumn("订单金额"),
                dateColumn()));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
