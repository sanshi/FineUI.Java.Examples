package com.fineui.java.examples.other;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 自定义事件同名映射。 */
@FineUIPage("other/custom-event-mapping")
public class CustomEventMapping extends PageBase {
    Label labResult;

    public void Page_Preview(Object sender, CustomEventArgs e) {
        labResult.setText("收到事件：" + e.getEventName());
    }

    public void Page_Check(Object sender, CustomEventArgs e) {
        labResult.setText("收到事件：" + e.getEventName());
    }
}
