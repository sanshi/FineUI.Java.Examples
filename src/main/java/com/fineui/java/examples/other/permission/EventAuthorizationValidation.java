package com.fineui.java.examples.other.permission;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.CheckPower;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.web.FineUIEventAuthorization;

/** 普通方法不能声明事件权限。 */
@FineUIPage("other/permission/event-authorization-validation")
public class EventAuthorizationValidation extends PageBase {
    Label labException;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        // 实际页面在 Page_Init 之前就会自动检查。单独验证错误类型，才能在本页展示异常和修正写法。
        try {
            FineUIEventAuthorization.validatePage(InvalidPage.class);
        } catch (IllegalStateException error) {
            labException.setText(error.getClass().getSimpleName());
            labResult.setText(error.getMessage());
        }
    }

    private static class InvalidPage {
        // 故意标在普通方法上。应将权限注解移到调用它的按钮事件上。
        @CheckPower("Save")
        private void saveDraft(String title) {
            // 保存草稿
        }
    }
}
