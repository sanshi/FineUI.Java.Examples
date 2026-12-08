package com.fineui.java.examples.gridrowheader;

import com.fineui.java.examples.gridcellmenu.CellMenuOrders;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-row-header/select-page-cells")
public class SelectPageCells extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(CellMenuOrders.dispatchRows());
            Grid1.dataBind();
        }
    }
}
