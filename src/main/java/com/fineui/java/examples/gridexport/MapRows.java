package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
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
    protected void bindGrid() {
        Grid1.setDataSource(mapRows());
        Grid1.dataBind();
    }

    private static List<Map<String, Object>> mapRows() {
        return List.of(Map.<String, Object>of("Id", 1, "Name", "陈晨", "Amount", new BigDecimal("1280.50"),
                "CreatedAt", LocalDateTime.of(2026, 11, 14, 0, 0), "InternalMemo", "机密备注 99001"));
    }

    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var exportColumns = resolveFixedColumns(List.of(
                ExcelColumn.<Map<String, Object>>text("Name", "姓名", row -> (String) row.get("Name")),
                ExcelColumn.<Map<String, Object>>number("Amount", "订单金额", row -> (BigDecimal) row.get("Amount"), "#,##0.00"),
                ExcelColumn.<Map<String, Object>>date("CreatedAt", "下单日期", row -> (LocalDateTime) row.get("CreatedAt"))));

        var rows = mapRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
