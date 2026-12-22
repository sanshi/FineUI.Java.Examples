package com.fineui.java.examples.dropdownbox;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownBox;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/**
 * 下拉单选框列表（用户输入值）演示页（路由 {@code drop-down-box/radio-button-list-enable-edit}）：下拉框开启
 * {@code enable-edit}，用户可在输入框直接键入自定义文本。回发时区分已有选项、自由输入和空选择。
 */
@FineUIPage("drop-down-box/radio-button-list-enable-edit")
public class RadioButtonListEnableEdit extends PageBase {

    DropDownBox DropDownBox1;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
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
