package com.fineui.java.examples.form;

import com.fineui.java.core.RawHtml;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.RadioItem;
import com.fineui.java.examples.code.PageBase;

/**
 * 单选按钮列表 - 禁用项演示页（路由 {@code form/radio-button-list-disabled}）：声明式 {@code enabled="false"} 与
 * 数据绑定禁用（按数据字段控制每项是否可选）两种方式；禁用项渲染 {@code f-state-disabled} 且不可选中。
 */
@FineUIPage("form/radio-button-list-disabled")
public class RadioButtonListDisabled extends PageBase {

    com.fineui.java.core.controls.RadioButtonList RadioButtonList1;
    com.fineui.java.core.controls.RadioButtonList RadioButtonList2;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            loadData();
        }
    }

    private void loadData() {
        for (int i = 1; i <= 4; i++) {
            RadioItem item = new RadioItem("数据绑定值 " + i, "item" + i);
            item.setEnabled(i > 2);
            RadioButtonList2.getItems().add(item);
        }
        RadioButtonList2.setSelectedValue("item3");
    }

    public void btnSubmit_Click(Object sender, EventArgs e) {
        showNotify(new RawHtml(FormSummary.of(RadioButtonList1, RadioButtonList2)));
    }

    public void btnServerGetSelectedValue_Click(Object sender, EventArgs e) {
        if (RadioButtonList1.getSelectedValue() != null) {
            showNotify("列表一的选中项：" + RadioButtonList1.getSelectedValue());
        } else {
            showNotify("列表一没有选中项！");
        }
    }

    public void btnServerSetSelectedValue_Click(Object sender, EventArgs e) {
        RadioButtonList1.setSelectedValue("value1");
    }
}
