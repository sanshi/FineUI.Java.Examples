package com.fineui.java.examples.code;

import com.fineui.java.web.FineUIEventAuthorize;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** 演示如何按权限名称选择拒绝操作的提示方式。 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@FineUIEventAuthorize(OperationPowerAuthorizer.class)
public @interface OperationPower {
    String value();
}
