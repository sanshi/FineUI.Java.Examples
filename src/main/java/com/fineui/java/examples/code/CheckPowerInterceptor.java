package com.fineui.java.examples.code;

import com.fineui.java.core.PageRegistry;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** 页面类上的权限由 Spring MVC 在页面初始化之前检查，首屏和回发均需通过。 */
@Component
public class CheckPowerInterceptor implements WebMvcConfigurer, HandlerInterceptor {
    private final PageRegistry pages;

    public CheckPowerInterceptor(PageRegistry pages) {
        this.pages = pages;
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

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        // 首次打开页面时直接返回独立的 403 页面，保留原地址。回发仍返回纯文本，避免把整页 HTML 交给回发脚本。
        if ("GET".equals(request.getMethod())) {
            ClassPathResource deniedPage = new ClassPathResource("templates/shared/access-denied.html");
            response.setContentType("text/html; charset=UTF-8");
            response.getOutputStream().write(deniedPage.getContentAsByteArray());
            return false;
        }

        response.setContentType("text/plain; charset=UTF-8");
        response.getWriter().write("您无权访问此页面！");
        return false;
    }
}
