package com.fineui.java.examples.autocolumn;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.examples.code.PageBase;

/** AutoColumn 响应式表单，三个按钮分别验证所在表单并报告提交结果。 */
@FineUIPage("autocolumn/nested-responsive-form")
public class NestedResponsiveForm extends PageBase {

    public void btnSubmitForm1_Click(Object sender, EventArgs e) {
        showNotify("表单 1 验证通过。");
    }

    public void btnSubmitForm2_Click(Object sender, EventArgs e) {
        showNotify("表单 2 验证通过。");
    }

    public void btnSubmitForm3_Click(Object sender, EventArgs e) {
        showNotify("表单 3 验证通过。");
    }
}
