package com.fineui.java.examples.dropdownbox;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownBox;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.Arrays;
import java.util.List;

/**
 * 下拉复选框列表（用户输入值）演示页（路由 {@code drop-down-box/check-box-list-enable-edit}）：下拉框多选并开启
 * {@code enable-edit}，用户可在输入框直接键入自定义文本。回发时区分已有选项、自由输入和空选择。
 */
@FineUIPage("drop-down-box/check-box-list-enable-edit")
public class CheckBoxListEnableEdit extends PageBase {

    DropDownBox DropDownBox1;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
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

    public void btnSelectItem6_Click(Object sender, EventArgs e) {
        // 后台更新下拉框的值，需要同时设置文本和值
        DropDownBox1.setTexts(Arrays.asList("PHP", "Basic"));
        DropDownBox1.setValues(Arrays.asList("php", "basic"));
    }
}
