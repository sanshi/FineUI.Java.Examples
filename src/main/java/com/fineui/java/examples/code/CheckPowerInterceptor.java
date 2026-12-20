package com.fineui.java.examples.code;

import com.fineui.java.autoconfigure.StateCodec;
import com.fineui.java.core.ClientCommand;
import com.fineui.java.core.MessageBoxKind;
import com.fineui.java.core.PageContext;
import com.fineui.java.core.PageRegistry;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** 页面类上的权限由 Spring MVC 在页面初始化之前检查，首屏和回发均需通过。 */
@Component
public class CheckPowerInterceptor implements WebMvcConfigurer, HandlerInterceptor {
    private final PageRegistry pages;
    private final StateCodec codec;

    public CheckPowerInterceptor(PageRegistry pages, StateCodec codec) {
        this.pages = pages;
        this.codec = codec;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this);
    }

    // 从服务器注册表读取当前页面的类级注解。首屏和回发都要先通过页面检查。
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String route = request.getRequestURI().substring(request.getContextPath().length());
        Class<?> page = pages.pageClass(route.startsWith("/") ? route.substring(1) : route);
        CheckPower rule = page == null ? null : page.getAnnotation(CheckPower.class);
        if (rule == null || CheckPowerAuthorizer.hasPower(rule, request)) {
            return true;
        }

        // 页面访问失败时才跳转。回发只提示权限变化，不替换当前页面。
        if ("GET".equals(request.getMethod())) {
            response.sendRedirect(request.getContextPath() + "/other/permission/access-denied");
        } else if ("POST".equals(request.getMethod()) && "true".equals(request.getHeader("X-FineUI-Ajax"))) {
            writePageDeniedAlert(response);
        } else {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        }
        return false;
    }

    private void writePageDeniedAlert(HttpServletResponse response) throws IOException {
        // 拦截器先于回发控制器运行，单独创建命令上下文，避免执行页面和控件事件。
        PageContext.begin(null, true);
        try {
            PageContext.execute(ClientCommand.alert("您已无权访问此页面，请联系管理员。", MessageBoxKind.Warning));
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(codec.write(Map.of("commands", PageContext.current().commands())));
        } finally {
            PageContext.clear();
        }
    }
}
