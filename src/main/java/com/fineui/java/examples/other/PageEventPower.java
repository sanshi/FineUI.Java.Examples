package com.fineui.java.examples.other;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.CheckPower;
import com.fineui.java.examples.code.PageBase;

/** 页面访问与操作权限。 */
@FineUIPage("other/page-event-power")
@CheckPower("View")
public class PageEventPower extends PageBase {
    Label labResult;

    @CheckPower("Publish")
    public void btnPublish_Click(Object sender, EventArgs e) {
        labResult.setText("发布事件已执行");
    }
}
