package com.fineui.java.examples.gridmove;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.PageContext;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-move/row-sort-tree-rules")
public class RowSortTreeRules extends PageBase {

    private static final DirectoryOrder.Mode MODE = DirectoryOrder.Mode.PROTECT_COMMON;

    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(DirectoryOrder.load(session(), MODE));
            Grid1.dataBind();
        }
    }

    public void Page_CustomEvent(Object sender, CustomEventArgs e) {
        if ("SaveDirectory".equals(e.getEventName())) {
            boolean saved = DirectoryOrder.save(session(), MODE, e.getArgument());
            PageContext.invokeFunction("showDirectorySaveResult", saved);
        }
    }
}
