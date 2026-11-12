package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.List;

/** 下拉列表多选、可编辑、非强制选择、带初始用户输入值演示页（路由 {@code drop-down-list/no-force-selection-init-value-multi-select}）。 */
@FineUIPage("drop-down-list/no-force-selection-init-value-multi-select")
public class NoForceSelectionInitValueMultiSelect extends PageBase {

    protected com.fineui.java.core.controls.DropDownList DropDownList1;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
    }

    public void btnSelectItem6_Click(Object sender, EventArgs e) {
        DropDownList1.setSelectedValueArray(new String[] {"Value4", "Value6"});
    }

    public void btnSetText_Click(Object sender, EventArgs e) {
        DropDownList1.setText("用户输入值");
    }

    public void btnGetSelection_Click(Object sender, EventArgs e) {
        if (DropDownList1.getSelectedValueArray().length > 0) {
            // 用户输入按文字回显，先编码动态文字，避免结果区把输入当作 HTML 标签解析。
            labResult.setText("选中项文本：" + htmlEncode(DropDownList1.getText()) + "<br/>选中项值：" + htmlEncode(String.join(", ", DropDownList1.getSelectedValueArray())));
        } else {
            labResult.setText("用户输入值：" + htmlEncode(DropDownList1.getText()));
        }
    }
}
