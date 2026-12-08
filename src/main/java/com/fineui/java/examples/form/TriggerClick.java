package com.fineui.java.examples.form;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.Alert;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.TriggerClickEventArgs;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.examples.code.PageBase;

/** 触发按钮点击事件。 */
@FineUIPage("form/trigger-click")
public class TriggerClick extends PageBase {
    TextBox tbxBill;

    public void tbxBill_Verify_Click(Object sender, TriggerClickEventArgs e) {
        String value = tbxBill.getValue();
        Alert.show("BX101".equals(value == null ? null : value.trim()) ? "校验通过" : "无权查看");
    }

    public void tbxBill_Details_Click(Object sender, TriggerClickEventArgs e) {
        String value = tbxBill.getValue();
        Alert.show("BX101".equals(value == null ? null : value.trim()) ? "交通费 80 元" : "无权查看");
    }

    public void btnSubmit_Click(Object sender, EventArgs e) {
        String value = tbxBill.getValue();
        Alert.show("当前单号 " + value);
    }
}
