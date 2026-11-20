package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/engine-comparison")
public final class EngineComparison extends ExcelExamplePage {
    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current");

        ExcelEngine engine = switch (request.engine()) {
            case "poi" -> ExcelEngine.POI;
            case "fastexcel" -> ExcelEngine.FASTEXCEL;
            default -> throw new IllegalArgumentException("请选择 Apache POI 或 fastexcel。");
        };

        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                textColumn("OrderNo"),
                textColumn("CustomerName"),
                amountColumn("订单金额"),
                dateColumn()));
        var plan = profile.resolve(request.columnIds());

        var rows = page(readOrders(request.customer(), request.sort(), request.variant()), request.pageIndex());

        var options = ExcelExportOptions.builder()
                .engine(engine)
                .fileName(engine == ExcelEngine.POI ? "订单-POI.xlsx" : "订单-fastexcel.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }
}
