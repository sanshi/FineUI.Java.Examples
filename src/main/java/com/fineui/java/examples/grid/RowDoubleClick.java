package com.fineui.java.examples.grid;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridRowEventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/** 行双击回发事件（路由 {@code grid/row-double-click}）。 */
@FineUIPage("grid/row-double-click")
public class RowDoubleClick extends PageBase {

    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
        }
    }

    public void Grid1_RowDoubleClick(Object sender, GridRowEventArgs e) {
        Object[] keys = Grid1.getDataKeys().get(e.getRowIndex());

        String message = String.format("你双击了第 %d 行，行ID：%s，姓名：%s", e.getRowIndex() + 1, keys[0], keys[1]);

        // 当次点击的业务列
        String columnId = e.getColumnID();
        if (columnId != null && !columnId.isEmpty()) {
            message += String.format("，列：%s", columnId);
        }

        showNotify(message);
    }
}
