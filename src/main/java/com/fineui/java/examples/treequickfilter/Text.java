package com.fineui.java.examples.treequickfilter;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.Tree;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("tree-quick-filter/text")
public class Text extends PageBase {
    Tree Tree1;
    Label labResult;

    public void btnRead_Click(Object sender, EventArgs e) {
        String keyword = Tree1.getQuickFilterText();
        labResult.setText("当前关键词：" + (keyword.isEmpty() ? "（空）" : keyword));
    }

    public void btnSet_Click(Object sender, EventArgs e) {
        Tree1.setQuickFilterText("陈庄");
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        Tree1.setQuickFilterText("");
    }
}
