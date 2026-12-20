package com.fineui.java.examples.other.clientcommand;

import com.fineui.java.core.Alert;
import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 确认后调用客户端函数。 */
@FineUIPage("other/client-command/function")
public class Function extends PageBase {
    Label labResult;

    public void btnRead_Click(Object sender, EventArgs e) {
        // 函数名固定，标题中的引号和 & 都是普通数据，无需自行拼接脚本。
        ClientCommand command = ClientCommand.invokeFunction("showTitle", 7, "研发组的 ‘A&B’ 计划");
        Alert alert = new Alert();
        alert.setMessage("已读取标题");
        alert.setOkCommand(command);
        alert.show();
    }
}
