package com.fineui.java.examples.gridmove;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.Json;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-move/row-sort-edit")
public class RowSortEdit extends PageBase {

    private static final String SAVED_ROWS_KEY = "GridMove.RowSortEdit";

    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var students = StudentGridData.rows();
            Object saved = session().getAttribute(SAVED_ROWS_KEY);
            var sorted = saved instanceof String json ? applyRows(students, Json.parse(json)) : null;
            Grid1.setDataSource(sorted != null ? sorted : students);
            Grid1.dataBind();
        }
    }

    // 每个原有学生必须恰好出现一次。只接受本页可编辑的姓名，其他字段仍从原数据源读取。
    private List<Map<String, Object>> applyRows(List<Map<String, Object>> original, JsonNode saved) {
        if (!saved.isArray() || saved.size() != original.size()) {
            return null;
        }
        var available = new HashMap<String, Map<String, Object>>();
        for (var student : original) {
            available.put(String.valueOf(student.get("Id")), student);
        }
        var sorted = new ArrayList<Map<String, Object>>();
        for (var item : saved) {
            if (!item.isObject() || item.size() != 2 || !item.path("id").isString() || !item.path("name").isString()) {
                return null;
            }
            var student = available.remove(item.get("id").asString());
            var name = item.get("name").asString();
            if (student == null || name.isBlank() || name.length() > 80) {
                return null;
            }
            student.put("Name", name);
            sorted.add(student);
        }
        return sorted;
    }

    public void Page_CustomEvent(Object sender, CustomEventArgs e) {
        if ("Grid1_RowSortEdit".equals(e.getEventName())) {
            var saved = Json.parse(e.getArgument()).path("students");
            if (applyRows(StudentGridData.rows(), saved) == null) {
                showNotify("学生顺序或姓名无效，请检查后再保存。");
                return;
            }
            session().setAttribute(SAVED_ROWS_KEY, saved.toString());
            showNotify("数据保存成功！");
        }
    }
}
