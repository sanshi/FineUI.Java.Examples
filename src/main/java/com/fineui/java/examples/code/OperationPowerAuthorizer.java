package com.fineui.java.examples.code;

import com.fineui.java.core.Alert;
import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.MessageBoxKind;
import com.fineui.java.web.EventAuthorizationFailedContext;
import com.fineui.java.web.FineUIEventAuthorizer;
import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import org.springframework.stereotype.Component;

@Component
public final class OperationPowerAuthorizer implements FineUIEventAuthorizer<OperationPower> {
    @Override
    public CompletableFuture<Boolean> authorize(OperationPower rule, HttpServletRequest request) {
        // 本示例固定模拟没有操作权限的账号。实际应用在这里查询当前账号的权限。
        return CompletableFuture.completedFuture(false);
    }

    @Override
    public Future<ClientCommand> onAuthorizationFailed(
            OperationPower rule, EventAuthorizationFailedContext context) {
        // 未单独处理的操作沿用 FineUI 的多语言警告。
        return switch (rule.value()) {
            case "Preview" -> CompletableFuture.completedFuture(
                    ClientCommand.alert("您没有预览权限。", MessageBoxKind.Warning));
            case "Publish" -> {
                Alert publishAlert = new Alert();
                publishAlert.setTitle("无法发布");
                publishAlert.setMessage("请联系管理员申请编辑权限。");
                publishAlert.setMessageBoxKind(MessageBoxKind.Warning);
                yield CompletableFuture.completedFuture(ClientCommand.alert(publishAlert));
            }
            case "Export" -> CompletableFuture.completedFuture(
                    ClientCommand.redirect("~/other/permission/operation-denied"));
            default -> FineUIEventAuthorizer.super.onAuthorizationFailed(rule, context);
        };
    }
}
