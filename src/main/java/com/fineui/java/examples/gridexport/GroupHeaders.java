package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelHeaderGroup;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/group-headers")
public final class GroupHeaders extends ExcelExamplePage {
    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current");

        var scores = new ExcelHeaderGroup("Scores", "成绩");
        var details = new ExcelHeaderGroup("Details", "单科");
        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                textColumn("OrderNo"),
                ExcelColumn.number("Chinese", "语文", row -> BigDecimal.valueOf(91), null, scores, details),
                ExcelColumn.number("Math", "数学", row -> BigDecimal.valueOf(89), null, scores, details),
                ExcelColumn.number("Total", "总分", row -> BigDecimal.valueOf(180), null, scores)));
        var plan = profile.resolve(request.columnIds());

        var rows = page(readOrders(request.customer(), request.sort(), request.variant()), request.pageIndex());

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }
}
