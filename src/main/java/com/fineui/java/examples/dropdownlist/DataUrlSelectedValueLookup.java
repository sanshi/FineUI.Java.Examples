package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.examples.code.PageBase;

/** 已选值回显的独立演示页面。 */
@FineUIPage("drop-down-list/data-url-selected-value-lookup")
public class DataUrlSelectedValueLookup extends PageBase {
    protected DropDownList ddlCustomer;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ddlCustomer.setSelectedValue("C00105");
        }
    }

    public void btnSelectPreset_Click(Object sender, EventArgs e) {
        ddlCustomer.setSelectedValue("C00308");
    }
}
