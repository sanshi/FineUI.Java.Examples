package com.fineui.java.examples.other.clientcommand;

import com.fineui.java.core.ActiveWindow;
import com.fineui.java.core.Alert;
import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.enums.Target;
import com.fineui.java.examples.code.PageBase;

/** 确认后关闭窗体并回发。 */
@FineUIPage("other/client-command/editor")
public class Editor extends PageBase {
    public void btnSave_Click(Object sender, EventArgs e) {
        ClientCommand command = ActiveWindow.hidePostBackCommand("saved");
        Alert alert = new Alert();
        alert.setMessage("保存成功");
        alert.setTarget(Target.Top);
        alert.setOkCommand(command);
        alert.show();
    }
}
