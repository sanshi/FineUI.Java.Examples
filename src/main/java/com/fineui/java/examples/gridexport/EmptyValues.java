package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/empty-values")
public final class EmptyValues extends ExcelExamplePage {
    @Override
    public String getVariant() {
        return "empty".equals(request().getParameter("variant")) ? "empty" : "";
    }

    @Override
    protected List<Map<String, Object>> readOrders(String customer, String sort, String variant) {
        return variant.equals("empty") ? List.of() : orderRows(customer, sort, 5, true, 2);
    }

    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current");

        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                amountColumn("订单金额"),
                dateColumn()));
        var plan = profile.resolve(request.columnIds());

        var rows = page(readOrders(request.customer(), request.sort(), request.variant()), request.pageIndex());

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }
}
