package com.fineui.java.examples.gridmove;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.List;
import java.util.Map;

@FineUIPage("grid-move/row-sort")
public class RowSort extends PageBase {

    Grid Grid1;
    Label labReset;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setEnableRowMove(true);
            bindTasks();
        }
    }

    private void bindTasks() {
        Grid1.setDataSource(List.of(
                Map.of("Id", "requirements", "Name", "需求确认"),
                Map.of("Id", "design", "Name", "设计评审"),
                Map.of("Id", "implementation", "Name", "开发实现"),
                Map.of("Id", "delivery", "Name", "交付验收")
        ));
        Grid1.dataBind();
    }

    public void btnReset_Click(Object sender, EventArgs e) {
        bindTasks();
        labReset.setText(Grid1.isEnableRowMove() ? "已恢复初始顺序，仍可拖拽排序。" : "已恢复初始顺序。");
    }
}
