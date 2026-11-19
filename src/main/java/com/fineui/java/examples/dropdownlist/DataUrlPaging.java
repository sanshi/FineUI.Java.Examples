package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 服务器分页的独立演示页面。 */
@FineUIPage("drop-down-list/data-url-paging")
public class DataUrlPaging extends PageBase {
    protected DropDownList ddlCustomer;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        labResult.setText(DataUrlCustomers.readSelection(java.util.Arrays.asList(ddlCustomer.getSelectedValueArray())));
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
    }
}
