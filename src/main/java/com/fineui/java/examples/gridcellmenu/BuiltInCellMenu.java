package com.fineui.java.examples.gridcellmenu;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-cell-menu/built-in-cell-menu")
public class BuiltInCellMenu extends PageBase {
    Grid Grid1;
    Grid Grid2;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(CellMenuOrders.rows());
            Grid1.dataBind();
            Grid2.setDataSource(CellMenuOrders.rows());
            Grid2.dataBind();
        }
    }
}
