package com.fineui.java.examples.code;

import com.fineui.java.core.ClientCommand;
import com.fineui.java.web.EventAuthorizationFailedContext;
import com.fineui.java.web.FineUIEventAuthorizer;
import jakarta.servlet.http.HttpServletRequest;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public final class AuditPowerAuthorizer implements FineUIEventAuthorizer<AuditPower> {
    public static final String LAST_DENIAL_KEY = "AuthorizationAudit.LastDenial";
    private static final Logger LOG = LoggerFactory.getLogger(AuditPowerAuthorizer.class);

    @Override
    public CompletableFuture<Boolean> authorize(AuditPower rule, HttpServletRequest request) {
        // 本示例固定模拟没有操作权限的账号。实际应用在这里查询当前账号的权限。
        return CompletableFuture.completedFuture(false);
    }

    @Override
    public CompletableFuture<ClientCommand> onAuthorizationFailed(
            AuditPower rule, EventAuthorizationFailedContext context) {
        String page = context.getPageType().getSimpleName();
        String method = context.getHandlerMethod().getName();
        LOG.warn("拒绝操作，权限 {}，事件 {}.{}", rule.value(), page, method);

        // 仅供本示例回看，将最近一条记录另存到当前会话。正式系统的内部日志应限制读取权限。
        context.getRequest().getSession().setAttribute(LAST_DENIAL_KEY, rule.value() + " · " + page + "." + method);
        return CompletableFuture.completedFuture(ClientCommand.empty());
    }
}
