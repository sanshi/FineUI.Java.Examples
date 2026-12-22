package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.ListItem;
import java.util.StringJoiner;
import org.springframework.web.util.HtmlUtils;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentData;

/** 下拉列表自定义项演示页（路由 {@code drop-down-list/custom-item-group-data-display-fields-multi-select}）。 */
@FineUIPage("drop-down-list/custom-item-group-data-display-fields-multi-select")
public class CustomItemGroupDataDisplayFieldsMultiSelect extends PageBase {

    protected com.fineui.java.core.controls.DropDownList DropDownList1;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            DropDownList1.setEnableMultiSelect(true);
            DropDownList1.setEnableGroup(true);
            DropDownList1.setEnableCheckBoxSelect(true);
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
        ListItem[] items = DropDownList1.getSelectedItemArray();
        if (items.length == 0) {
            labResult.setText("无选中项");
            return;
        }

        StringJoiner names = new StringJoiner(", ");
        StringJoiner values = new StringJoiner(", ");
        for (ListItem item : items) {
            names.add(item.getText());
            values.add(item.getValue());
        }
        // 结果标签需要换行，只让固定的换行标记作为 HTML 输出。
        labResult.setText("选中项文本：" + HtmlUtils.htmlEscape(names.toString())
                + "<br/>选中项值：" + HtmlUtils.htmlEscape(values.toString()));
    }
}
