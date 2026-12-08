package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.numberRows;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.examples.code.StudentGridData;
import com.fineui.java.exporting.ExcelColumn;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelHeaderGroup;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-export/group-headers-html-comparison")
public final class GroupHeadersHtmlComparison extends ExcelExamplePage {
    @Override
    protected List<Map<String, Object>> visibleRows() {
        return StudentGridData.rows();
    }

    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("all");

        // “分组一”覆盖姓名到总成绩，“考试成绩”只覆盖三门成绩列。
        var studentGroup = new ExcelHeaderGroup("StudentGroup", "分组一");
        var scores = new ExcelHeaderGroup("Scores", "考试成绩");
        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                ExcelColumn.number("Number", "序号", row -> BigDecimal.valueOf((int) row.get("Number")), null),
                ExcelColumn.text("Name", "姓名", row -> (String) row.get("Name"), studentGroup),
                ExcelColumn.text("Gender", "性别", GroupHeadersHtmlComparison::gender, studentGroup),
                ExcelColumn.number("ChineseScore", "语文成绩", row -> BigDecimal.valueOf((int) row.get("ChineseScore")),
                        null, studentGroup, scores),
                ExcelColumn.number("MathScore", "数学成绩", row -> BigDecimal.valueOf((int) row.get("MathScore")),
                        null, studentGroup, scores),
                ExcelColumn.number("TotalScore", "总成绩", row -> BigDecimal.valueOf((int) row.get("TotalScore")),
                        null, studentGroup, scores),
                ExcelColumn.text("Major", "所学专业", row -> (String) row.get("Major")),
                ExcelColumn.date("LogTime", "注册日期", row -> (LocalDateTime) row.get("LogTime"))));
        var plan = profile.resolve(request.columnIds());

        var rows = StudentGridData.rows();
        numberRows(rows, "Number", 0);

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("学生成绩.xlsx").build();

        ExcelExporter.export(rows, plan, options, response);
    }

    private static String gender(Map<String, Object> row) {
        return (int) row.get("Gender") == 1 ? "男" : "女";
    }
}
