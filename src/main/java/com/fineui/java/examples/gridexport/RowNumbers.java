package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.PAGE_SIZE;
import static com.fineui.java.examples.gridexport.ExcelExampleData.fullOrderCount;
import static com.fineui.java.examples.gridexport.ExcelExampleData.numberRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/row-numbers")
public final class RowNumbers extends ExcelExamplePage {
    @Override
    protected List<Map<String, Object>> readOrders(String customer, String sort, String variant) {
        return orderRows(customer, sort, fullOrderCount(customer));
    }

    @Override
    public int getPageIndex() {
        return readPageIndex();
    }

    @Override
    protected List<Map<String, Object>> visibleRows() {
        var rows = super.visibleRows();
        numberRows(rows, "Sequence", 0);
        return rows;
    }

    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current");

        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                ExcelColumn.number("Sequence", "序号", row -> BigDecimal.valueOf((int) row.get("Sequence")), null),
                textColumn("OrderNo")));
        var plan = profile.resolve(request.columnIds());

        var rows = page(readOrders(request.customer(), request.sort(), request.variant()), request.pageIndex());

        int start = request.variant().equals("query") ? request.pageIndex() * PAGE_SIZE : 0;
        numberRows(rows, "Sequence", start);

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }
}
