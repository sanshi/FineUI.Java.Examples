package com.fineui.java.examples.dropdownlist;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;

/** 独立 JSON 入口和固定状态演示，不执行 FineUI 业务事件回发。 */
@RestController
public class DataUrlDataController {
    @RequestMapping(value = "/drop-down-list/data-url-data", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<?> query(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) Integer pageIndex,
            @RequestParam(required = false) Integer pageSize,
            @RequestParam(required = false) String selectedValues,
            @RequestParam(defaultValue = "false") boolean basic,
            @RequestParam(required = false) String source,
            @RequestParam(required = false) String region,
            @RequestParam(required = false) String scenario,
            @RequestParam(required = false) String caseId,
            HttpServletRequest request, HttpServletResponse response) throws InterruptedException {
        if ("slow".equals(scenario))
        {
            Thread.sleep(800);
        }
        if ("empty".equals(scenario))
        {
            return ResponseEntity.ok(java.util.Map.of("recordCount", 0, "data", java.util.List.of()));
        }
        if ("retry".equals(scenario)) {
            if (caseId == null || !caseId.matches("[a-f0-9]{32}"))
            {
                return ResponseEntity.badRequest().body("演示编号无效。");
            }
            String cookiePrefix = "fineui-dropdown-retry-";
            String cookieName = cookiePrefix + caseId;
            Cookie[] incoming = request.getCookies() == null ? new Cookie[0] : request.getCookies();
            boolean tried = Arrays.stream(incoming)
                    .anyMatch(cookie -> cookie.getName().equals(cookieName) && cookie.getValue().equals("1"));
            if (!tried) {
                // 每组演示使用独立 Cookie，避免两个页签覆盖；顺序创建时只保留最近八组。
                java.util.List<Cookie> previous = Arrays.stream(incoming)
                        .filter(cookie -> cookie.getName().startsWith(cookiePrefix)
                                && cookie.getName().length() == cookiePrefix.length() + 32).toList();
                for (int index = 0; index < previous.size() - 7; index++) {
                    Cookie expired = new Cookie(previous.get(index).getName(), "");
                    expired.setPath(request.getRequestURI());
                    expired.setMaxAge(0);
                    response.addCookie(expired);
                }
                Cookie cookie = new Cookie(cookieName, "1");
                cookie.setHttpOnly(true);
                cookie.setPath(request.getRequestURI());
                cookie.setMaxAge(300);
                cookie.setAttribute("SameSite", "Lax");
                response.addCookie(cookie);
                return ResponseEntity.status(503).body("模拟首次请求失败，请重试。");
            }
        }
        try {
            return ResponseEntity.ok(DataUrlCustomers.query(query, pageIndex, pageSize, selectedValues, basic, source, region));
        } catch (JsonProcessingException | IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body("客户查询参数不正确。");
        }
    }
}
