package com.fineui.java.examples.other;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 自定义事件统一处理后跳过专用事件。 */
@FineUIPage("other/custom-event-handled")
public class CustomEventHandled extends PageBase {
    Label labResult;
    private String trace;

    public void Page_CustomEvent(Object sender, CustomEventArgs e) {
        trace = "统一事件";
        if ("Page_Check".equals(e.getEventName())) {
            // 本次操作已经完成，保留结果并跳过专用方法。普通返回仍会继续执行专用方法。
            e.setHandled(true);
            labResult.setText(trace + "已处理");
        }
    }

    public void Page_Preview(Object sender, CustomEventArgs e) {
        labResult.setText(trace + " → 专用事件");
    }

    public void Page_Check(Object sender, CustomEventArgs e) {
        labResult.setText(trace + " → 专用事件");
    }
}
