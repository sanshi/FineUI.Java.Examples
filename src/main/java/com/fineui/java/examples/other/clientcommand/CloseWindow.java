package com.fineui.java.examples.other.clientcommand;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.Window;
import com.fineui.java.examples.code.PageBase;

/** 确认后关闭窗体并回发。 */
@FineUIPage("other/client-command/close-window")
public class CloseWindow extends PageBase {
    Label labResult;

    Window Window1;

    public void Window1_Close(Object sender, EventArgs e) {
        String argument = (String) e.getArgument("closeArgument");
        labResult.setText(argument == null || argument.isEmpty()
                ? "窗体已关闭"
                : "收到关闭参数：" + argument);
    }
}
