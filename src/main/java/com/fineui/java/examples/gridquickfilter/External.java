package com.fineui.java.examples.gridquickfilter;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.enums.ClientModule;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-quick-filter/external")
public class External extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            getPageManager().requireModules(ClientModule.GridQuickFilter);
            Grid1.setDataSource(Students.ALL);
            Grid1.dataBind();
        }
    }
}
