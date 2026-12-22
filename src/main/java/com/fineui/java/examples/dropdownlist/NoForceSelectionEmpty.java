package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.List;

/** 下拉列表可编辑、非强制选择、初始下拉选项为空演示页（路由 {@code drop-down-list/no-force-selection-empty}）。 */
@FineUIPage("drop-down-list/no-force-selection-empty")
public class NoForceSelectionEmpty extends PageBase {

    protected com.fineui.java.core.controls.DropDownList DropDownList1;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            DropDownList1.replaceSelectionWithUserInput("初始自定义值");
        }
    }

    public void btnRebindData_Click(Object sender, EventArgs e) {
        // 下拉列表默认回传当前选项，后台可以据此在有数据和空列表之间切换。
        if (DropDownList1.getItems().isEmpty()) {
            DropDownList1.setDataSource(List.of(
                    "可选项1", "可选项2", "可选项3", "可选项4", "可选项5", "可选项6",
                    "可选择项7", "可选择项8", "可选择项9"));
            DropDownList1.dataBind();
        } else {
            // 只清空候选项，保留用户输入的文字。需要全部重置时再调用 clearSelection()。
            DropDownList1.getItems().clear();
        }
    }

    public void btnSetText_Click(Object sender, EventArgs e) {
        DropDownList1.replaceSelectionWithUserInput("用户输入值");
    }

    public void btnGetSelection_Click(Object sender, EventArgs e) {
        // 结果标签允许显示 HTML，先编码用户输入和选项文字。
        String text = htmlEncode(DropDownList1.getText());
        String value = DropDownList1.getSelectedValue();
        if (DropDownList1.isUserInput()) {
            labResult.setText("用户输入值：" + text);
        } else if (value != null) {
            labResult.setText(String.format("选中项：%s（值：%s）", text, htmlEncode(value)));
        } else {
            labResult.setText("无选中项");
        }
    }
}
