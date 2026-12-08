package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.displayName;
import static com.fineui.java.examples.gridexport.ExcelExampleData.phoneColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@FineUIPage("grid-export/value-conversion")
public final class ValueConversion extends ExcelExamplePage {
    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var exportColumns = resolveFixedColumns(List.of(
                phoneColumn(),
                ExcelColumn.text("Status", displayName("status"), row -> row.getApproved() ? "已完成" : "待审批"),
                ExcelColumn.bool("Approved", displayName("approved"), DemoOrder::getApproved),
                ExcelColumn.text("ApprovalText", displayName("approvalText"), DemoOrder::getApprovalText)));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
