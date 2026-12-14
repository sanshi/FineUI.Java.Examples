package com.fineui.java.examples.panel;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.Tool;
import com.fineui.java.examples.code.PageBase;

/** 展示工具点击后和其他按钮回发时的按下状态。 */
@FineUIPage("panel/tools-pressed")
public class ToolsPressed extends PageBase {

    Tool toolPreview;
    Label labResult;

    public void toolPreview_Click(Object sender, EventArgs e) {
        labResult.setText(toolPreview.isPressed() ? "预览已开启" : "预览已关闭");
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        labResult.setText(toolPreview.isPressed() ? "读取结果：已按下" : "读取结果：未按下");
    }

    public void btnReset_Click(Object sender, EventArgs e) {
        toolPreview.setPressed(false);
        labResult.setText("预览已关闭");
    }
}
