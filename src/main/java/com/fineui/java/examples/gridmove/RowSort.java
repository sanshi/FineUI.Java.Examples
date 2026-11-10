package com.fineui.java.examples.gridmove;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.Json;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-move/row-sort")
public class RowSort extends PageBase {

    private static final String SAVED_ORDER_SESSION_KEY = "GridMove.RowSort";

    Grid Grid1;
    Label labReset;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Object savedOrder = session().getAttribute(SAVED_ORDER_SESSION_KEY);
            loadData(savedOrder instanceof List<?> rowIds ? rowIds : List.of());
        }
    }

    private void loadData(List<?> savedOrder) {
        List<Map<String, Object>> students = StudentGridData.rows();
        // 只保存行 ID。新加入的学生若没有保存位置，按初始顺序追加在已排序学生之后。
        students.sort(Comparator.comparingInt(row -> {
            int index = savedOrder.indexOf(String.valueOf(row.get("Id")));
            return index >= 0 ? index : Integer.MAX_VALUE;
        }));
        Grid1.setDataSource(students);
        Grid1.dataBind();
    }

    public void btnReset_Click(Object sender, EventArgs e) {
        loadData(List.of());
        labReset.setText("已恢复初始顺序，仍可拖拽排序。");
    }

    public void Page_CustomEvent(Object sender, CustomEventArgs e) {
        if ("Grid1_RowSort".equals(e.getEventName())) {
            List<String> rowIds = new ArrayList<>();
            for (JsonNode id : Json.parse(e.getArgument()).path("rowIds")) {
                rowIds.add(id.asString());
            }
            session().setAttribute(SAVED_ORDER_SESSION_KEY, rowIds);
            showNotify("数据保存成功！");
        }
    }
}
