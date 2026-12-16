package com.fineui.java.examples.code;

import com.fineui.java.web.FineUIEventAuthorize;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** 演示如何记录拒绝访问的事件入口。 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@FineUIEventAuthorize(AuditPowerAuthorizer.class)
public @interface AuditPower {
    String value();
}
