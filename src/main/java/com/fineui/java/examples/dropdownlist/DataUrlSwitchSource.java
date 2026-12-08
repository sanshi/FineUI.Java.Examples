package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 数据源切换与联动的独立演示页面。 */
@FineUIPage("drop-down-list/data-url-switch-source")
public class DataUrlSwitchSource extends PageBase {
    protected DropDownList ddlCustomer;
    protected DropDownList ddlRegion;
    protected DropDownList ddlRegionCustomer;
    protected Label labRegionResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ddlCustomer.setSelectedValue("C00308");
            ddlRegionCustomer.setSelectedValue("C00105");
        }
    }

    public void btnChangeSource_Click(Object sender, EventArgs e) {
        ddlCustomer.setForceSelection(true);
        ddlCustomer.setDataUrl("/drop-down-list/data-url-data?source=second");
    }

    public void btnRestoreSource_Click(Object sender, EventArgs e) {
        ddlCustomer.setForceSelection(true);
        ddlCustomer.setDataUrl("/drop-down-list/data-url-data?source=first");
    }

    public void btnReadRegion_Click(Object sender, EventArgs e) {
        String region = "shenzhen".equals(ddlRegion.getSelectedValue()) ? "shenzhen" : "shanghai";
        labRegionResult.setText(DataUrlCustomers.readSelection(
                java.util.Arrays.asList(ddlRegionCustomer.getSelectedValueArray()), null, region));
    }

    public void ddlRegion_SelectedIndexChanged(Object sender, EventArgs e) {
        String region = "shenzhen".equals(ddlRegion.getSelectedValue()) ? "shenzhen" : "shanghai";
        // 地区改变时先撤销上一地区的客户，再按新范围查询。
        ddlRegionCustomer.clearSelection();
        ddlRegionCustomer.setDataUrl("/drop-down-list/data-url-data?region=" + region);
    }
}
