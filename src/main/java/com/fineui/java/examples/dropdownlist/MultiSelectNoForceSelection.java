package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/**
 * 下拉列表多选演示页（路由 {@code drop-down-list/multi-select-no-force-selection}）。
 */
@FineUIPage("drop-down-list/multi-select-no-force-selection")
public class MultiSelectNoForceSelection extends PageBase {

    protected com.fineui.java.core.controls.DropDownList DropDownList1;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
    }

    public void btnSelectItem6_Click(Object sender, EventArgs e) {
        DropDownList1.setSelectedValue("Value6");
    }

    public void btnGetSelection_Click(Object sender, EventArgs e) {
        // 结果标签允许显示 HTML，先编码用户输入和选项文字。
        String text = htmlEncode(DropDownList1.getText());
        String[] values = DropDownList1.getSelectedValueArray();
        if (DropDownList1.isUserInput()) {
            labResult.setText("用户输入值：" + text);
        } else if (values.length > 0) {
            labResult.setText(String.format("选中项文本：%s<br/>选中项值：%s", text, htmlEncode(String.join(", ", values))));
        } else {
            labResult.setText("无选中项");
        }
    }
}
