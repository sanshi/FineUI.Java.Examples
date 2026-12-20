package com.fineui.java.examples.other.clientcommand;

import com.fineui.java.core.Alert;
import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.examples.code.PageBase;

/** 确认后跳转页面。 */
@FineUIPage("other/client-command/redirect")
public class Redirect extends PageBase {
    public void btnContinue_Click(Object sender, EventArgs e) {
        ClientCommand command = ClientCommand.redirect("~/other/client-command/execute");
        Alert alert = new Alert();
        alert.setMessage("即将打开命令示例");
        alert.setOkCommand(command);
        alert.show();
    }
}
