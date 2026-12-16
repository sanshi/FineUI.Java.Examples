package com.fineui.java.examples.other;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.web.FineUIEventAuthorization;
import com.fineui.java.web.FineUIEventAuthorize;
import com.fineui.java.web.FineUIEventAuthorizer;
import jakarta.servlet.http.HttpServletRequest;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.CompletableFuture;
import org.springframework.stereotype.Component;

/** 检查后台事件权限声明。 */
@FineUIPage("other/event-authorization-validation")
public class EventAuthorizationValidation extends PageBase {
    Label labResult;

    public void btnValidate_Click(Object sender, EventArgs e) {
        try {
            FineUIEventAuthorization.validatePage(InvalidPage.class);
        } catch (IllegalStateException error) {
            labResult.setText(error.getMessage());
        }
    }

    // 单独检查错误写法，避免当前示例页面初始化失败。应将权限声明移到触发保存的后台事件。
    private static class InvalidPage {
        @CheckPower("Save")
        public void SaveDraft(String title) {
        }
    }

    // 示例账号只有预览权限。实际应用应根据当前登录用户和权限服务判断。
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @FineUIEventAuthorize(PowerAuthorizer.class)
    public @interface CheckPower {
        String value();
    }

    @Component("EventAuthorizationValidationPowerAuthorizer")
    public static class PowerAuthorizer implements FineUIEventAuthorizer<CheckPower> {
        @Override
        public CompletableFuture<Boolean> authorize(CheckPower rule, HttpServletRequest request) {
            return CompletableFuture.completedFuture("Preview".equals(rule.value()));
        }
    }
}
