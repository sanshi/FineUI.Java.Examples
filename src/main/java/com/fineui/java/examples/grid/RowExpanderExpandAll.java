package com.fineui.java.examples.grid;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;
import com.fineui.java.examples.code.StudentGridData2;

/**
 * 行扩展列（展开全部，路由 {@code grid/row-expander-expand-all}）：{@code expand-all-row-expanders=true} 初始展开全部，
 * 重新绑定数据后仍保持展开；配「展开全部 / 折叠全部」按钮（客户端）。
 */
@FineUIPage("grid/row-expander-expand-all")
public class RowExpanderExpandAll extends PageBase {

    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindNextDataSource();
        }
    }

    private void bindNextDataSource() {
        // 两批数据交替绑定，便于区分重绑和展开动作。例如从 12 行切到 22 行后，新行也应展开详情。
        boolean useSecondSource = "source1".equals(Grid1.getAttribute("data-source-key"));
        Grid1.setDataSource(useSecondSource ? StudentGridData2.rows() : StudentGridData.rows());
        Grid1.dataBind();
        Grid1.setAttribute("data-source-key", useSecondSource ? "source2" : "source1");
    }

    public void Button1_Click(Object sender, EventArgs e) {
        bindNextDataSource();
    }
}
