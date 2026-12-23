package com.fineui.java.examples.gridquickfilter;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.gridurl.FileTreeData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-quick-filter/tree")
public class Tree extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(FileTreeData.all());
            Grid1.dataBind();
        }
    }
}
