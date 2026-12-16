package com.fineui.java.examples.other;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.AuditPower;
import com.fineui.java.examples.code.AuditPowerAuthorizer;
import com.fineui.java.examples.code.PageBase;

/** 记录被拒绝的事件。 */
@FineUIPage("other/authorization-audit")
public class AuthorizationAudit extends PageBase {
    Label labResult;

    @AuditPower("Delete")
    public void btnDelete_Click(Object sender, EventArgs e) {
        labResult.setText("单条删除事件已执行");
    }

    @AuditPower("Delete")
    public void btnDeleteSelected_Click(Object sender, EventArgs e) {
        labResult.setText("批量删除事件已执行");
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        String entry = (String) session().getAttribute(AuditPowerAuthorizer.LAST_DENIAL_KEY);
        labResult.setText(entry == null ? "当前会话还没有记录" : entry);
    }
}
