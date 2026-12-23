package com.fineui.java.examples.gridquickfilter;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-quick-filter/text")
public class Text extends PageBase {
    Grid Grid1;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(Students.ALL);
            Grid1.dataBind();
        }
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        String keyword = Grid1.getQuickFilterText();
        labResult.setText("当前关键词：" + (keyword.isEmpty() ? "（空）" : keyword));
    }

    public void btnSet_Click(Object sender, EventArgs e) {
        Grid1.setQuickFilterText("物理");
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        Grid1.setQuickFilterText("");
    }
}
