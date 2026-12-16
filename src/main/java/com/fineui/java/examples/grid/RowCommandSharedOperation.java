package com.fineui.java.examples.grid;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridCommandEventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.CheckPower;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/** 行命令和按钮共用业务方法。 */
@FineUIPage("grid/row-command-shared-operation")
public class RowCommandSharedOperation extends PageBase {
    Label labResult;
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
        }
    }

    @CheckPower("Preview")
    public void Grid1_Preview(Object sender, GridCommandEventArgs e) {
        preview("行 ID " + e.getRowID());
    }

    @CheckPower("Preview")
    public void btnPreviewAll_Click(Object sender, EventArgs e) {
        preview("全部记录");
    }

    @CheckPower("Publish")
    public void btnPublish_Click(Object sender, EventArgs e) {
        labResult.setText("已发布");
    }

    // 权限在两个回发入口分别检查。普通方法只负责业务逻辑，直接调用时不会再次授权。
    private void preview(String scope) {
        labResult.setText("预览范围：" + scope);
    }
}
