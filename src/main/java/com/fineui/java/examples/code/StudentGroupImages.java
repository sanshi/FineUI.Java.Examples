package com.fineui.java.examples.code;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.springframework.core.io.ClassPathResource;

/** 每次导出读取一次相同分组的图标，让 HTML 和 Excel 都能离线查看。 */
public final class StudentGroupImages {
    private final Map<Integer, byte[]> images = new HashMap<>();

    public byte[] read(int group) {
        return images.computeIfAbsent(group, StudentGroupImages::load);
    }

    public String inlineSource(int group) {
        return "data:image/png;base64," + Base64.getEncoder().encodeToString(read(group));
    }

    private static byte[] load(int group) {
        // 分组 1 对应示例内置的 res/images/16/1.png，文件路径来自服务器数据。
        try (InputStream input = new ClassPathResource("static/res/images/16/" + group + ".png").getInputStream()) {
            return input.readAllBytes();
        } catch (IOException error) {
            throw new UncheckedIOException(error);
        }
    }
}
