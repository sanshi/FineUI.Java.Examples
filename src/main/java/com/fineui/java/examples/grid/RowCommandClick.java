package com.fineui.java.examples.grid;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridCommandEventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/** 行命令绑定后台方法。 */
@FineUIPage("grid/row-command-click")
public class RowCommandClick extends PageBase {
    Label labResult;
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
        }
    }

    public void Grid1_View(Object sender, GridCommandEventArgs e) {
        labResult.setText("查看行 ID " + e.getRowID());
    }

    public void Grid1_Mark(Object sender, GridCommandEventArgs e) {
        labResult.setText("标记行 ID " + e.getRowID());
    }
}
