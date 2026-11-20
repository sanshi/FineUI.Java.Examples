package com.fineui.java.examples.gridexport;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

record ExcelDownloadRequest(HttpServletRequest request) {
    private static final Pattern EDIT = Pattern.compile("Inputs\\[([0-9]+)]");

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

    Map<Integer, BigDecimal> readEdits() {
        Map<Integer, BigDecimal> edits = new HashMap<>();
        for (var field : request.getParameterMap().entrySet()) {
            var match = EDIT.matcher(field.getKey());
            if (!match.matches()) {
                continue;
            }

            String[] values = field.getValue();
            if (values.length != 1 || values[0].length() > 32 || edits.size() >= ExcelExampleData.PAGE_SIZE) {
                throw new IllegalArgumentException("当前页编辑数据无效。");
            }
            BigDecimal value = new BigDecimal(values[0]);
            if (value.signum() < 0 || value.compareTo(BigDecimal.valueOf(1000000)) > 0
                    || edits.put(Integer.parseInt(match.group(1)), value) != null) {
                throw new IllegalArgumentException("存在重复或超出范围的编辑值。");
            }
        }
        return edits;
    }

    static String parameter(HttpServletRequest request, String key) {
        String value = request.getParameter(key);
        return value == null ? "" : value;
    }

    private static int integer(String value) {
        return value.isEmpty() ? 0 : Integer.parseInt(value);
    }
}
