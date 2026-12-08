package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 远程多选与跨页保留的独立演示页面。 */
@FineUIPage("drop-down-list/data-url-cross-page-selection")
public class DataUrlCrossPageSelection extends PageBase {
    protected DropDownList ddlCustomer;
    protected DropDownList ddlInitialCustomers;
    protected Label labResult;
    protected Label labInitialResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ddlInitialCustomers.setSelectedValueArray(new String[] { "C00105", "C00308" });
        }
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        labResult.setText(DataUrlCustomers.readSelection(java.util.Arrays.asList(ddlCustomer.getSelectedValueArray())));
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
    }

    public void btnReadInitial_Click(Object sender, EventArgs e) {
        labInitialResult.setText(DataUrlCustomers.readSelection(java.util.Arrays.asList(ddlInitialCustomers.getSelectedValueArray())));
    }
}
