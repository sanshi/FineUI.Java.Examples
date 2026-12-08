package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-clipboard/fill-handle")
public class FillHandle extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(FillScheduleData.rows());
            Grid1.dataBind();
        }
    }
}
