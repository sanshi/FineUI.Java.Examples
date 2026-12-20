package com.fineui.java.examples.other.clientcommand;

import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.MessageBoxKind;
import com.fineui.java.core.PageContext;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 创建与执行客户端命令。 */
@FineUIPage("other/client-command/execute")
public class Execute extends PageBase {
    Label labResult;

    public void btnCreate_Click(Object sender, EventArgs e) {
        // 只创建动作，不登记到本次响应，因此用户只会看到结果区的变化。
        ClientCommand command = ClientCommand.notify("草稿已保存", MessageBoxKind.Success);
        labResult.setText("已创建通知命令");
    }

    public void btnExecute_Click(Object sender, EventArgs e) {
        ClientCommand command = ClientCommand.notify("草稿已保存", MessageBoxKind.Success);
        PageContext.execute(command);
        labResult.setText("已登记通知命令");
    }
}
