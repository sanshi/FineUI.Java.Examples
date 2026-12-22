package com.fineui.java.examples.dropdownbox;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownBox;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/**
 * 下拉表格（单选，用户输入值）演示页（路由 {@code drop-down-box/grid-enable-edit}）：下拉框 {@code enable-edit=true}
 * 允许用户在输入框直接键入。回发时区分表格选项、自由输入和清空选择。
 */
@FineUIPage("drop-down-box/grid-enable-edit")
public class GridEnableEdit extends PageBase {

    DropDownBox DropDownBox1;
    com.fineui.java.core.controls.Grid Grid1;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
        }
    }

    public void btnGetSelection_Click(Object sender, EventArgs e) {
        // 结果标签允许显示 HTML，先编码用户输入和选项文字。
        String text = htmlEncode(DropDownBox1.getText());
        String value = DropDownBox1.getValue();
        if (DropDownBox1.isUserInput()) {
            labResult.setText("用户输入值：" + text);
        } else if (value != null) {
            labResult.setText(String.format("下拉框文本：%s（值：%s）", text, htmlEncode(value)));
        } else {
            labResult.setText("下拉框为空");
        }
    }
}
