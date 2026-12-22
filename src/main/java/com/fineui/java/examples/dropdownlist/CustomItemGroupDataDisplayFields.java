package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.ListItem;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentData;

/** 下拉列表自定义项演示页（路由 {@code drop-down-list/custom-item-group-data-display-fields}）。 */
@FineUIPage("drop-down-list/custom-item-group-data-display-fields")
public class CustomItemGroupDataDisplayFields extends PageBase {

    protected com.fineui.java.core.controls.DropDownList DropDownList1;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            DropDownList1.setEnableGroup(true);
            for (StudentData.Student s : StudentData.STUDENTS) {
                ListItem item = new ListItem(s.name(), s.id());
                item.setGroup(s.major());
                item.setDisplay("<div class=\"item-text\">" + s.name()
                        + "</div><div class=\"item-desc\">" + s.desc() + "</div>");
                DropDownList1.getItems().add(item);
            }
        }
    }

    public void btnGetSelection_Click(Object sender, EventArgs e) {
        ListItem item = DropDownList1.getSelectedItem();
        if (item == null) {
            labResult.setText("无选中项");
        } else {
            labResult.setText("选中项：" + item.getText() + "（值：" + item.getValue() + "）");
        }
    }
}
