package com.fineui.java.examples.gridrowheader;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.gridclipboard.CellRangeOrders;

@FineUIPage("grid-row-header/append-row-and-column-ranges")
public class AppendRowAndColumnRanges extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(CellRangeOrders.headerRows());
            Grid1.dataBind();
        }
    }
}
