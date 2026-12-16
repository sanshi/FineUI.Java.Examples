package com.fineui.java.examples.code;

import com.fineui.java.web.FineUIEventAuthorizer;
import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.CompletableFuture;
import org.springframework.stereotype.Component;

/** FineUI 在执行回发事件前检查操作权限，拒绝时显示提示，当前页面仍可继续使用。 */
@Component
public class CheckPowerAuthorizer implements FineUIEventAuthorizer<CheckPower> {
    // 示例账号能查看页面和预览草稿。访客链接只会减少权限，实际项目应从服务器读取登录账号的权限。
    static boolean hasPower(CheckPower rule, HttpServletRequest request) {
        if ("1".equals(request.getParameter("guest"))) {
            return false;
        }

        return "View".equals(rule.value()) || "Preview".equals(rule.value());
    }

    @Override
    public CompletableFuture<Boolean> authorize(CheckPower rule, HttpServletRequest request) {
        return CompletableFuture.completedFuture(hasPower(rule, request));
    }
}
