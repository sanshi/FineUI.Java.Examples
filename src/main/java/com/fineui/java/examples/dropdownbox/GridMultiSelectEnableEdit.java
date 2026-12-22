package com.fineui.java.examples.dropdownbox;

import java.util.List;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownBox;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/**
 * 下拉表格（多选，用户输入值）演示页（路由 {@code drop-down-box/grid-multi-select-enable-edit}）：多选下拉表格
 * {@code enable-edit=true} 允许用户自行输入。回发时区分已有选项、自由输入和空选择。
 */
@FineUIPage("drop-down-box/grid-multi-select-enable-edit")
public class GridMultiSelectEnableEdit extends PageBase {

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
        List<String> values = DropDownBox1.getValues();
        if (DropDownBox1.isUserInput()) {
            labResult.setText("用户输入值：" + text);
        } else if (!values.isEmpty()) {
            labResult.setText(String.format("下拉框文本：%s（值：%s）", text, htmlEncode(String.join(", ", values))));
        } else {
            labResult.setText("下拉框为空");
        }
    }
}
