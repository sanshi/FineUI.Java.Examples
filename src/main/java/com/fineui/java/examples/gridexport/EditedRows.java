package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/edited-rows")
public final class EditedRows extends ExcelExamplePage {
    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current");

        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                textColumn("OrderNo"),
                amountColumn("订单金额")));
        var plan = profile.resolve(request.columnIds());

        var rows = page(readOrders(request.customer(), request.sort(), request.variant()), request.pageIndex());

        var edits = request.readEdits();
        // 只将本次输入合并进导出数据，示例数据源继续保留原值。
        for (var row : rows) {
            BigDecimal value = edits.remove((int) row.get("Id"));
            if (value != null) {
                row.put("Amount", value);
            }
        }
        if (!edits.isEmpty()) {
            throw new IllegalArgumentException("存在不属于当前页的编辑值。");
        }

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }
}
