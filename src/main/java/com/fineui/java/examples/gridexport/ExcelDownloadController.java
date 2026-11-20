package com.fineui.java.examples.gridexport;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fineui.java.core.PageRegistry;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/** 独立下载请求按页面地址定位后台模型，省去重建表格和处理页面回发。 */
@RestController
public final class ExcelDownloadController {
    private static final ObjectMapper JSON = new ObjectMapper();
    private final PageRegistry pages;

    public ExcelDownloadController(PageRegistry pages) {
        this.pages = pages;
    }

    @PostMapping("/grid-export/{topic}/download")
    public void download(@PathVariable("topic") String topic, HttpServletRequest request,
                         HttpServletResponse response) throws IOException {
        var factory = pages.factory("grid-export/" + topic);
        if (factory == null || !(factory.get() instanceof ExcelExamplePage page)) {
            problem(response, 404, "找不到导出页面。");
            return;
        }

        try {
            page.download(new ExcelDownloadRequest(request), response);
        } catch (IllegalArgumentException error) {
            if (response.isCommitted()) {
                throw error;
            }
            problem(response, 400, error.getMessage());
        }
    }

    static void problem(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/problem+json");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        JSON.writeValue(response.getOutputStream(), Map.of("status", status, "title", message));
    }
}
