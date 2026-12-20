package com.fineui.java.examples.other.clientcommand;

import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.PageContext;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

/** 中止回发后的确认动作。 */
@FineUIPage("other/client-command/abort")
public class Abort extends PageBase {
    Label labResult;

    public void btnSubmit_Click(Object sender, EventArgs e) {
        // 先登记一次更新，便于验证中止回发后这段文字不会出现在页面上。
        labResult.setText("正在提交");
        ClientCommand command = ClientCommand.notify("请重新选择记录");
        PageContext.abortPage("记录已删除", command);
    }
}
