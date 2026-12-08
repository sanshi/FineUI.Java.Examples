package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.numberRows;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.examples.code.StudentGridData;
import com.fineui.java.examples.code.StudentGroupImages;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/visible-image-columns")
public final class VisibleImageColumns extends ExcelExamplePage {
    @Override
    protected List<Map<String, Object>> visibleRows() {
        return StudentGridData.rows();
    }

    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("all");

        var images = new StudentGroupImages();
        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                ExcelColumn.number("Number", "序号", row -> BigDecimal.valueOf((int) row.get("Number")), null),
                ExcelColumn.text("Name", "姓名", row -> (String) row.get("Name")),
                ExcelColumn.text("Gender", "性别", VisibleImageColumns::gender),
                ExcelColumn.number("EntranceYear", "入学年份", row -> BigDecimal.valueOf((int) row.get("EntranceYear")), null),
                ExcelColumn.bool("AtSchool", "是否在校", row -> (Boolean) row.get("AtSchool")),
                ExcelColumn.text("Major", "所学专业", row -> (String) row.get("Major")),
                ExcelColumn.picture("Group", "分组", row -> images.read((int) row.get("Group"))),
                ExcelColumn.date("LogTime", "注册日期", row -> (LocalDateTime) row.get("LogTime"))));
        var plan = profile.resolve(request.columnIds());

        var rows = StudentGridData.rows();
        numberRows(rows, "Number", 0);

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("学生分组.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }

    private static String gender(Map<String, Object> row) {
        return (int) row.get("Gender") == 1 ? "男" : "女";
    }
}
