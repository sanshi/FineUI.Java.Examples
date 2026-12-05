package com.fineui.java.examples.gridexport;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;

record ExcelDownloadRequest(HttpServletRequest request) {
    void validate(String... scopes) {
        if (!(customer().equals("C001") || customer().equals("C002"))
                || !(sort().equals("id") || sort().equals("amount"))
                || pageIndex() < 0 || pageIndex() > 2) {
            throw new IllegalArgumentException("导出参数无效。");
        }
        if (!Arrays.asList(scopes).contains(scope())) {
            throw new IllegalArgumentException("本页不支持该导出范围。");
        }
    }

    List<String> columnIds() {
        String[] values = request.getParameterValues("ColumnIds");
        return values == null ? List.of() : List.of(values);
    }

    String customer() {
        return parameter(request, "customer");
    }

    String sort() {
        return parameter(request, "sort");
    }

    String scope() {
        return parameter(request, "scope");
    }

    String variant() {
        return parameter(request, "variant");
    }

    String engine() {
        return parameter(request, "engine");
    }

    int pageIndex() {
        return integer(parameter(request, "pageIndex"));
    }

    int rowId() {
        return integer(parameter(request, "rowId"));
    }

    static String parameter(HttpServletRequest request, String key) {
        String value = request.getParameter(key);
        return value == null ? "" : value;
    }

    private static int integer(String value) {
        return value.isEmpty() ? 0 : Integer.parseInt(value);
    }
}
