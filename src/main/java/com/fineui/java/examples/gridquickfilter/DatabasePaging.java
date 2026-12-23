package com.fineui.java.examples.gridquickfilter;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.GridPageEventArgs;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-quick-filter/database-paging")
public class DatabasePaging extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindPage();
        }
    }

    private void bindPage() {
        // 只将当前页交给浏览器过滤，记录总数仍按后台的查询结果计算。
        Grid1.setRecordCount(Students.ALL.size());
        Grid1.setDataSource(Students.ALL.stream()
            .skip((long) Grid1.getPageIndex() * Grid1.getPageSize())
            .limit(Grid1.getPageSize())
            .toList());
        Grid1.dataBind();
    }

    public void Grid1_PageIndexChanged(Object sender, GridPageEventArgs e) {
        bindPage();
    }
}
