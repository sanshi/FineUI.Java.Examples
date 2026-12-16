package com.fineui.java.examples.grid;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridCommandEventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/** 行命令统一处理后跳过专用事件。 */
@FineUIPage("grid/row-command-handled")
public class RowCommandHandled extends PageBase {
    Label labResult;
    Grid Grid1;
    private String trace;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
        }
    }

    public void Grid1_RowCommand(Object sender, GridCommandEventArgs e) {
        trace = "统一事件";
        if ("Mark".equals(e.getCommandName())) {
            // 本次操作已经完成，保留结果并跳过专用方法。普通返回仍会继续执行专用方法。
            e.setHandled(true);
            labResult.setText(trace + "已处理");
        }
    }

    public void Grid1_View(Object sender, GridCommandEventArgs e) {
        labResult.setText(trace + " → 专用事件");
    }

    public void Grid1_Mark(Object sender, GridCommandEventArgs e) {
        labResult.setText(trace + " → 专用事件");
    }
}
