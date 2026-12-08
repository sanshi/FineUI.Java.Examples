package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.displayName;
import static com.fineui.java.examples.gridexport.ExcelExampleData.orderNoColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.requestedColumns;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.examples.code.StudentGroupImages;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportColumns;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@FineUIPage("grid-export/images")
public final class Images extends ExcelExamplePage {
    @Override
    void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String engineName = request.getParameter("engine");
        ExcelEngine engine = switch (engineName == null ? "" : engineName) {
            case "poi" -> ExcelEngine.POI;
            case "fastexcel" -> ExcelEngine.FASTEXCEL;
            default -> throw new IllegalArgumentException("请选择 Apache POI 或 fastexcel。");
        };

        byte[] picture = new StudentGroupImages().read(DemoOrder.PICTURE_GROUP);

        List<ExcelColumn<DemoOrder>> allowedColumns = List.of(
                orderNoColumn(),
                ExcelColumn.picture("Picture", displayName("picture"), row -> picture));
        var exportColumns = ExcelExportColumns.select(allowedColumns, requestedColumns(request));

        var rows = visibleRows();

        var options = ExcelExportOptions.builder()
                .engine(engine)
                .fileName(engine == ExcelEngine.POI ? "订单-POI.xlsx" : "订单-fastexcel.xlsx").build();

        ExcelExporter.export(rows, exportColumns, options, response);
    }
}
