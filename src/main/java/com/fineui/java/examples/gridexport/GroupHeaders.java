package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.displayName;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderNoColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.requestedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelHeaderGroup;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@FineUIPage("grid-export/group-headers")
public final class GroupHeaders extends ExcelExamplePage {
    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        var scores = new ExcelHeaderGroup("Scores", "成绩");
        var details = new ExcelHeaderGroup("Details", "单科");
        var profile = new ExcelProfile<DemoOrder>(List.of(
                orderNoColumn(),
                ExcelColumn.number("Chinese", displayName("chinese"), row -> BigDecimal.valueOf(row.getChinese()), null, scores, details),
                ExcelColumn.number("Math", displayName("math"), row -> BigDecimal.valueOf(row.getMath()), null, scores, details),
                ExcelColumn.number("Total", displayName("total"), row -> BigDecimal.valueOf(row.getTotal()), null, scores)));
        var exportColumns = profile.resolveColumns(requestedColumns(request));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
