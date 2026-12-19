package com.fineui.java.examples.code;

import com.fineui.java.core.Alert;
import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.MessageBoxKind;
import com.fineui.java.web.EventAuthorizationFailedContext;
import com.fineui.java.web.FineUIEventAuthorizer;
import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.CompletableFuture;
import org.springframework.stereotype.Component;

@Component
public final class OperationPowerAuthorizer implements FineUIEventAuthorizer<OperationPower> {
    @Override
    public CompletableFuture<Boolean> authorize(OperationPower rule, HttpServletRequest request) {
        // 本示例固定模拟没有操作权限的账号。实际应用在这里查询当前账号的权限。
        return CompletableFuture.completedFuture(false);
    }

    @Override
    public CompletableFuture<ClientCommand> onAuthorizationFailed(
            OperationPower rule, EventAuthorizationFailedContext context) {
        // 只返回希望浏览器执行的动作，FineUI 负责中止回发，丢弃其它更新。
        ClientCommand command = switch (rule.value()) {
            case "Preview" -> ClientCommand.alert("您没有预览权限。", MessageBoxKind.Warning);
            case "Publish" -> {
                Alert publishAlert = new Alert();
                publishAlert.setTitle("无法发布");
                publishAlert.setMessage("请联系管理员申请编辑权限。");
                publishAlert.setMessageBoxKind(MessageBoxKind.Warning);
                yield ClientCommand.alert(publishAlert);
            }
            case "Export" -> ClientCommand.redirect("~/content/other/authorization-feedback/operation-denied.html");
            default -> ClientCommand.alert("您无权进行此操作！", MessageBoxKind.Warning);
        };
        return CompletableFuture.completedFuture(command);
    }
}
