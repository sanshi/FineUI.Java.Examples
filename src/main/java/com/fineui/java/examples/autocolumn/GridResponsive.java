package com.fineui.java.examples.autocolumn;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/** AutoColumn 页面中的响应式卡片表格。 */
@FineUIPage("autocolumn/grid-responsive")
public class GridResponsive extends PageBase {
    Grid Grid1;
    Grid Grid2;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
            Grid2.setDataSource(StudentGridData.rows());
            Grid2.dataBind();
        }
    }
}
