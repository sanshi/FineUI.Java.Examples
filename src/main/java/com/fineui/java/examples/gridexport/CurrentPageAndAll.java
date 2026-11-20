package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.fullOrderCount;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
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

@FineUIPage("grid-export/current-page-and-all")
public final class CurrentPageAndAll extends ExcelExamplePage {
    @Override
    protected List<Map<String, Object>> readOrders(String customer, String sort, String variant) {
        return orderRows(customer, sort, fullOrderCount(customer));
    }

    @Override
    public int getPageIndex() {
        return readPageIndex();
    }

    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current", "all");

        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                textColumn("OrderNo"),
                textColumn("CustomerName"),
                amountColumn("订单金额"),
                dateColumn()));
        var plan = profile.resolve(request.columnIds());

        // 两个按钮共用查询和列规则，只有“导出当前页”会截取本页记录。
        var rows = readOrders(request.customer(), request.sort(), request.variant());
        if (request.scope().equals("current")) {
            rows = page(rows, request.pageIndex());
        }

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }
}
