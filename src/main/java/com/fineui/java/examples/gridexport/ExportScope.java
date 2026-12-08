package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderRows;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.resolveFixedColumns;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/export-scope")
public final class ExportScope extends ExcelExamplePage {
    public int getPageIndex() {
        String pageIndex = request().getParameter("pageIndex");
        if ("1".equals(pageIndex)) {
            return 1;
        }
        return "2".equals(pageIndex) ? 2 : 0;
    }

    @Override
    protected List<Map<String, Object>> visibleRows() {
        return page(orderRows(45), getPageIndex());
    }

    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String scope = request.getParameter("scope");
        if (!"current".equals(scope) && !"all".equals(scope)) {
            throw new IllegalArgumentException("请选择导出当前页或全部结果。");
        }

        var exportColumns = resolveFixedColumns(List.of(
                textColumn("OrderNo"),
                textColumn("CustomerName"),
                amountColumn("订单金额"),
                dateColumn()));

        // 两个按钮共用查询和列规则，只有“导出当前页”会截取本页记录。
        var rows = orderRows(45);
        if ("current".equals(scope)) {
            String pageIndex = request.getParameter("pageIndex");
            rows = switch (pageIndex == null ? "" : pageIndex) {
                case "0" -> page(rows, 0);
                case "1" -> page(rows, 1);
                case "2" -> page(rows, 2);
                default -> throw new IllegalArgumentException("导出当前页时，请指定有效的页码。");
            };
        }

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
