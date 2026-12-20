package com.fineui.java.examples.other.permission;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.CheckPower;
import com.fineui.java.examples.code.PageBase;

/** 为按钮事件分别声明权限。 */
@FineUIPage("other/permission/event-power")
public class EventPower extends PageBase {
    Label labResult;

    // 示例账号可以预览，不能发布。两个按钮都可点击，以便观察后台事件的权限检查。
    @CheckPower("Preview")
    public void btnPreview_Click(Object sender, EventArgs e) {
        labResult.setText("预览事件已执行");
    }

    @CheckPower("Publish")
    public void btnPublish_Click(Object sender, EventArgs e) {
        labResult.setText("发布事件已执行");
    }
}
