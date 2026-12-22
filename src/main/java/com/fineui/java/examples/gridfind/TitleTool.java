package com.fineui.java.examples.gridfind;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.enums.ClientModule;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

@FineUIPage("grid-find/title-tool")
public class TitleTool extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            getPageManager().requireModules(ClientModule.GridFind);
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
        }
    }
}
