package com.fineui.java.examples.code;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonScriptDataTest {

    @Test
    void responseBodyKeepsRawJsonCharacters() {
        // 下载失败时，浏览器应能直接读取原始标题，不能收到给网页显示用的 HTML 实体。
        String title = "客户 A&B 的金额必须 < 100";

        String body = Json.stringify(Map.of("title", title));

        assertTrue(body.contains(title));
        assertEquals(title, Json.parse(body).get("title").asString());
    }

    @Test
    void scriptDataKeepsOriginalValueWithoutEndingTheTag() {
        String original = "</script><script>alert(1)</script>&";

        String encoded = Json.encodeForScriptData(Map.of("name", original));

        // 数据仍能被 JSON.parse 还原，但 HTML 解析器不会把其中的结束标签当作真正的标签。
        assertFalse(encoded.contains("</script>"));
        assertEquals(original, Json.parse(encoded).get("name").asString());
    }
}
