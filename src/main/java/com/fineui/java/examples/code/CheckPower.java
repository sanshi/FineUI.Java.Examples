package com.fineui.java.examples.code;

import com.fineui.java.web.FineUIEventAuthorize;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** 页面类上的 @CheckPower("View") 由页面拦截器检查，回发事件上的 @CheckPower("Publish") 由 FineUI 检查。 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
@FineUIEventAuthorize(CheckPowerAuthorizer.class)
public @interface CheckPower {
    String value();
}
