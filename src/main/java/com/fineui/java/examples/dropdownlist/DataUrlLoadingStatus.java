package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.examples.code.PageBase;

/** 加载状态与失败重试的独立演示页面。 */
@FineUIPage("drop-down-list/data-url-loading-status")
public class DataUrlLoadingStatus extends PageBase {
    protected DropDownList ddlCustomer;

    public void Page_Load(Object sender, EventArgs e) {
    }

    public void btnSlow_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
        ddlCustomer.setDataUrl("/drop-down-list/data-url-data?scenario=slow");
    }

    public void btnEmpty_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
        ddlCustomer.setDataUrl("/drop-down-list/data-url-data?scenario=empty");
    }

    public void btnFailure_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
        ddlCustomer.setDataUrl("/drop-down-list/data-url-data?scenario=retry&caseId=" + java.util.UUID.randomUUID().toString().replace("-", ""));
    }

    public void btnInvalidSelection_Click(Object sender, EventArgs e) {
        ddlCustomer.clearSelection();
        ddlCustomer.setDataUrl("/drop-down-list/data-url-data");
        ddlCustomer.setSelectedValue("C99999");
    }
}
