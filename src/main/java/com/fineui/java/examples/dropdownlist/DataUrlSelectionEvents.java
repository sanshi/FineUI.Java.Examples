package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 选择事件与回发恢复的独立演示页面。 */
@FineUIPage("drop-down-list/data-url-selection-events")
public class DataUrlSelectionEvents extends PageBase {
    protected DropDownList ddlCustomer;
    protected Label labEventResult;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ddlCustomer.setSelectedValue("C00105");
        }
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        labResult.setText(DataUrlCustomers.readSelection(java.util.Arrays.asList(ddlCustomer.getSelectedValueArray())));
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
    }

    public void ddlCustomer_SelectedIndexChanged(Object sender, EventArgs e) {
        labEventResult.setText("用户选择变化：" + DataUrlCustomers.readSelection(java.util.Arrays.asList(ddlCustomer.getSelectedValueArray())));
    }
}
