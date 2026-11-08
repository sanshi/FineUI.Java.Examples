package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.examples.code.PageBase;

/** 填写说明与下方错误提示，支持后台更新、清空及读取说明。 */
@FineUIPage("form/field-helper-text")
public class FieldHelperText extends PageBase {
    TextBox tbxEmail;
    Label labResult;

    public void btnUpdate_Click(Object sender, EventArgs e) {
        tbxEmail.setHelperText("请填写部门公共邮箱，便于同事接收后续通知。");
    }

    public void btnClearHelper_Click(Object sender, EventArgs e) {
        tbxEmail.setHelperText(null);
    }

    public void btnRead_Click(Object sender, EventArgs e) {
        labResult.setText("当前填写说明：" + tbxEmail.getHelperText());
    }
}
