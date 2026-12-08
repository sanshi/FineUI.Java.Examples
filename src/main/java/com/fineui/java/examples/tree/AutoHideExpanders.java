package com.fineui.java.examples.tree;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.CheckBox;
import com.fineui.java.core.controls.Tree;
import com.fineui.java.examples.code.PageBase;

/** 演示切换地区数据时，树自动收起或恢复展开占位。 */
@FineUIPage("tree/auto-hide-expanders")
public class AutoHideExpanders extends PageBase {
    Tree Tree1;
    CheckBox cbxAutoHide;

    public void cbxAutoHide_CheckedChanged(Object sender, EventArgs e) {
        Tree1.setAutoHideExpanders(cbxAutoHide.isChecked());
    }
}
