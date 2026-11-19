package com.fineui.java.examples.block;

import com.fineui.java.core.BuildConstants;
import com.fineui.java.core.FStateCodec;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** 验证三个响应式表单的按钮都能完成服务端回发，并返回各自的成功通知。 */
@SpringBootTest(properties = "fineui.security-csrf=false")
@AutoConfigureMockMvc
class FormPostbackTest {

    private static final ObjectMapper JSON = new ObjectMapper();
    private static final Pattern PAGE_CONFIG = Pattern.compile(
            "<script\\b[^>]*\\bid=\"FineUIPageConfig\"[^>]*>([\\s\\S]*?)</script>");
    private static final List<String> CHILD_COLLECTIONS = List.of("items", "bars", "tools", "menu");

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @CsvSource({
            "btnSubmitForm1, 表单 1 验证并提交成功！",
            "btnSubmitForm2, 表单 2 验证并提交成功！",
            "btnSubmitForm3, 表单 3 验证并提交成功！"
    })
    void submitReturnsSuccessNotice(String buttonId, String message) throws Exception {
        // 保留目标按钮在真实页面中的祖先，避免把 Panel 内的按钮伪造成根控件而触发层级校验。
        // 这里只验证事件接线；工具栏的匿名 ID 也从首屏取得，不依赖模板分配的具体编号。
        String html = mockMvc.perform(get("/block/form"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        Matcher config = PAGE_CONFIG.matcher(html);
        assertTrue(config.find(), "响应式表单应输出首屏控件配置");
        JsonNode controls = JSON.readTree(config.group(1)).get("controls");
        JsonNode buttonPath = retainButtonPath(controls, buttonId);
        assertNotNull(buttonPath, "首屏控件树应包含提交按钮及其祖先");
        String state = JSON.writeValueAsString(buttonPath);
        String encodedState = BuildConstants.LOCAL_DEBUG ? state : FStateCodec.encode(state, 23);

        mockMvc.perform(post("/block/form")
                        .header("X-FineUI-Ajax", "true")
                        .param("__EVENTTARGET", buttonId)
                        .param("__EVENTARGUMENT", "click")
                        .param("__FSTATE", encodedState))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.commands[0].type").value("message.notify"))
                .andExpect(jsonPath("$.commands[0].message").value(message));
    }

    private static JsonNode retainButtonPath(JsonNode node, String buttonId) {
        if (node == null) {
            return null;
        }
        if (node.isArray()) {
            ArrayNode retained = JSON.createArrayNode();
            for (JsonNode child : node) {
                JsonNode path = retainButtonPath(child, buttonId);
                if (path != null) {
                    retained.add(path);
                }
            }
            return retained.isEmpty() ? null : retained;
        }
        if (!node.isObject() || !node.has("id") || !node.has("type")) {
            return null;
        }
        ObjectNode retained = JSON.createObjectNode();
        retained.set("type", node.get("type"));
        retained.set("id", node.get("id"));
        boolean containsButton = buttonId.equals(node.path("id").asText());
        for (String collection : CHILD_COLLECTIONS) {
            JsonNode children = retainButtonPath(node.get(collection), buttonId);
            if (children != null) {
                retained.set(collection, children);
                containsButton = true;
            }
        }
        return containsButton ? retained : null;
    }
}
