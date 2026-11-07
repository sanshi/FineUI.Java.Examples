package com.fineui.java.examples.tabstrip;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("tab-strip/reorder")
public class Reorder extends PageBase {

    com.fineui.java.core.controls.TabStrip TabStrip1;
    Label labResult;

    public void OpenFirst(Object sender, EventArgs e) {
        TabStrip1.setActiveTabIndex(0);
        labResult.setText("后台第一项：" + TabStrip1.childrenIn("items").get(0).get("title"));
    }

    public void OpenHome(Object sender, EventArgs e) {
        TabStrip1.activateTab("tabHome");
    }
}
