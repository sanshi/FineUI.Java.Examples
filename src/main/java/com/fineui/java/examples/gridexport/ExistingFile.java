package com.fineui.java.examples.gridexport;

import com.fineui.java.core.FineUIPage;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;

@FineUIPage("grid-export/existing-file")
public final class ExistingFile extends ExcelExamplePage {
    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        var menu = new ClassPathResource("static/res/menu.xml");
        response.setContentType("text/xml");
        response.setHeader("Content-Disposition", ContentDisposition.attachment()
                .filename("示例菜单.xml", StandardCharsets.UTF_8).build().toString());
        response.setContentLengthLong(menu.contentLength());
        try (InputStream input = menu.getInputStream()) {
            input.transferTo(response.getOutputStream());
        }
    }
}
