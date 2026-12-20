package com.fineui.java.examples.other.permission;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.CheckPower;
import com.fineui.java.examples.code.PageBase;

/** 页面权限和操作权限。 */
@FineUIPage("other/permission/page-event-power")
@CheckPower("View")
public class PageEventPower extends PageBase {
    Label labResult;

    @CheckPower("Preview")
    public void btnPreview_Click(Object sender, EventArgs e) {
        labResult.setText("预览事件已执行");
    }

    @CheckPower("Publish")
    public void btnPublish_Click(Object sender, EventArgs e) {
        labResult.setText("发布事件已执行");
    }
}
