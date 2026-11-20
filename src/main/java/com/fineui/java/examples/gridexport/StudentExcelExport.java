package com.fineui.java.examples.gridexport;

import com.fineui.java.examples.code.StudentGridData;
import com.fineui.java.examples.code.StudentGroupImages;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class StudentExcelExport {
    private static final ExcelHeaderGroup STUDENT_GROUP = new ExcelHeaderGroup("StudentGroup", "分组一");
    private static final ExcelHeaderGroup SCORES = new ExcelHeaderGroup("Scores", "考试成绩");

    private StudentExcelExport() {}

    static boolean matches(String scenario) {
        return scenario.equals("StudentGroupHeaders") || scenario.equals("StudentImages");
    }

    static void download(String scenario, String scope, String[] columnIds, HttpServletResponse response)
            throws IOException {
        if (!scope.equals("all")) {
            throw new IllegalArgumentException("请选择下载完整的学生表格。");
        }

        boolean grouped = scenario.equals("StudentGroupHeaders");
        var profile = new ExcelProfile<>(columns(grouped));
        var plan = profile.resolve(columnIds == null ? List.of() : List.of(columnIds));
        List<Map<String, Object>> students = StudentGridData.rows();
        for (int index = 0; index < students.size(); index++) {
            students.get(index).put("Number", index + 1);
        }

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName(grouped ? "学生成绩.xlsx" : "学生分组.xlsx")
                .build();
        ExcelExporter.export(students, plan, options, response);
    }

    private static List<ExcelColumn<Map<String, Object>>> columns(boolean grouped) {
        List<ExcelColumn<Map<String, Object>>> rules = new ArrayList<>();
        rules.add(ExcelColumn.number("Number", "序号", row -> BigDecimal.valueOf((int) row.get("Number")), null));

        if (grouped) {
            // “分组一”覆盖姓名到总成绩，“考试成绩”只覆盖其中三列成绩。
            rules.add(ExcelColumn.text("Name", "姓名", row -> (String) row.get("Name"), STUDENT_GROUP));
            rules.add(ExcelColumn.text("Gender", "性别", StudentExcelExport::gender, STUDENT_GROUP));
            rules.add(ExcelColumn.number("ChineseScore", "语文成绩", row -> BigDecimal.valueOf((int) row.get("ChineseScore")),
                    null, STUDENT_GROUP, SCORES));
            rules.add(ExcelColumn.number("MathScore", "数学成绩", row -> BigDecimal.valueOf((int) row.get("MathScore")),
                    null, STUDENT_GROUP, SCORES));
            rules.add(ExcelColumn.number("TotalScore", "总成绩", row -> BigDecimal.valueOf((int) row.get("TotalScore")),
                    null, STUDENT_GROUP, SCORES));
            rules.add(ExcelColumn.text("Major", "所学专业", row -> (String) row.get("Major")));
        } else {
            var images = new StudentGroupImages();
            rules.add(ExcelColumn.text("Name", "姓名", row -> (String) row.get("Name")));
            rules.add(ExcelColumn.text("Gender", "性别", StudentExcelExport::gender));
            rules.add(ExcelColumn.number("EntranceYear", "入学年份", row -> BigDecimal.valueOf((int) row.get("EntranceYear")), null));
            rules.add(ExcelColumn.bool("AtSchool", "是否在校", row -> (Boolean) row.get("AtSchool")));
            rules.add(ExcelColumn.text("Major", "所学专业", row -> (String) row.get("Major")));
            rules.add(ExcelColumn.picture("Group", "分组", row -> images.read((int) row.get("Group"))));
        }

        rules.add(ExcelColumn.date("LogTime", "注册日期", row -> (LocalDateTime) row.get("LogTime")));
        return rules;
    }

    private static String gender(Map<String, Object> row) {
        return (int) row.get("Gender") == 1 ? "男" : "女";
    }
}
