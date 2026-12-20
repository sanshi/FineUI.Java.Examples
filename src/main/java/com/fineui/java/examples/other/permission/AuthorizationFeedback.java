package com.fineui.java.examples.other.permission;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.OperationPower;
import com.fineui.java.examples.code.PageBase;

/** 权限不足时弹框或跳转。 */
@FineUIPage("other/permission/authorization-feedback")
public class AuthorizationFeedback extends PageBase {
    Label labResult;

    @OperationPower("Preview")
    public void btnPreview_Click(Object sender, EventArgs e) {
        labResult.setText("预览事件已执行");
    }

    @OperationPower("Publish")
    public void btnPublish_Click(Object sender, EventArgs e) {
        labResult.setText("发布事件已执行");
    }

    @OperationPower("Export")
    public void btnExport_Click(Object sender, EventArgs e) {
        labResult.setText("导出事件已执行");
    }
}
