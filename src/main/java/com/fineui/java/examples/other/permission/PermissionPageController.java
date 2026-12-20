package com.fineui.java.examples.other.permission;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

/** 页面访问被拒绝时返回 403，操作权限说明页则可以正常阅读。 */
@Controller
public class PermissionPageController {

    @GetMapping("/other/permission/access-denied")
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String accessDenied() {
        return "other/permission/access-denied";
    }

    @GetMapping("/other/permission/operation-denied")
    public String operationDenied() {
        return "other/permission/operation-denied";
    }
}
