package com.fineui.java.examples.gridexport;

import static com.fineui.java.examples.gridexport.ExcelExampleData.amountColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.dateColumn;
import static com.fineui.java.examples.gridexport.ExcelExampleData.page;
import static com.fineui.java.examples.gridexport.ExcelExampleData.textColumn;
import static com.fineui.java.examples.gridexport.ExcelDownloadRequest.parameter;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@FineUIPage("grid-export/cancellation")
public final class Cancellation extends ExcelExamplePage {
    @Override
    void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException {
        request.validate("current");

        var profile = new ExcelProfile<Map<String, Object>>(List.of(
                textColumn("OrderNo"),
                textColumn("CustomerName"),
                amountColumn("订单金额"),
                dateColumn()));
        var plan = profile.resolve(request.columnIds());

        var rows = page(readOrders(request.customer(), request.sort(), request.variant()), request.pageIndex());

        var options = ExcelExportOptions.builder()
                .engine(ExcelEngine.POI)
                .fileName("订单-POI.xlsx").build();

        HttpServletRequest servletRequest = request.request();
        Ticket ticket = findTicket(servletRequest);
        if (ticket == null || !ticket.started().compareAndSet(false, true)) {
            ExcelDownloadController.problem(response, 409, "导出票据已过期，请重新开始。");
            return;
        }
        try {
            var download = withDownloadNotice(response, ticket, servletRequest.isSecure());
            ExcelExporter.export(readSlowly(rows), plan, options, download, ticket.cancelled()::get);
        } finally {
            releaseTicket(servletRequest.getSession(false), ticket);
        }
    }

    private static HttpServletResponse withDownloadNotice(HttpServletResponse response, Ticket ticket, boolean secure) {
        return new HttpServletResponseWrapper(response) {
            @Override
            public void setHeader(String name, String value) {
                // 写出附件头时文件已经生成，用本次票据通知页面恢复按钮。
                if ("Content-Disposition".equalsIgnoreCase(name)) {
                    var ready = new Cookie("fineui-excel-" + ticket.id(), "1");
                    ready.setMaxAge(60);
                    ready.setPath("/");
                    ready.setSecure(secure);
                    ready.setAttribute("SameSite", "Lax");
                    addCookie(ready);
                }
                super.setHeader(name, value);
            }
        };
    }

    private static final String TICKET = Cancellation.class.getName() + ".ticket";
    private static final long TICKET_MILLIS = 90_000;

    @RestController
    static final class DownloadTickets {
        @PostMapping("/grid-export/cancellation/download/prepare")
        public Map<String, String> prepare(HttpSession session) {
            var ticket = new Ticket(UUID.randomUUID().toString(), System.currentTimeMillis() + TICKET_MILLIS,
                    new AtomicBoolean(), new AtomicBoolean());
            synchronized (session) {
                Object previous = session.getAttribute(TICKET);
                if (previous instanceof Ticket running) {
                    running.cancelled().set(true);
                }
                session.setAttribute(TICKET, ticket);
            }
            return Map.of("ticket", ticket.id());
        }

        @PostMapping("/grid-export/cancellation/download/cancel")
        public void cancel(HttpServletRequest request, HttpServletResponse response) {
            Ticket ticket = findTicket(request);
            if (ticket != null) {
                ticket.cancelled().set(true);
            }
            response.setStatus(204);
        }
    }

    private static Ticket findTicket(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        Object candidate = session == null ? null : session.getAttribute(TICKET);
        if (candidate instanceof Ticket ticket && ticket.expires() > System.currentTimeMillis()
                && ticket.id().equals(parameter(request, "ticket"))) {
            return ticket;
        }
        return null;
    }

    private static void releaseTicket(HttpSession session, Ticket ticket) {
        if (session != null) {
            synchronized (session) {
                if (session.getAttribute(TICKET) == ticket) {
                    session.removeAttribute(TICKET);
                }
            }
        }
    }

    private static Iterable<Map<String, Object>> readSlowly(List<Map<String, Object>> rows) {
        // 延长示例的读数阶段，让用户能看到取消在准备文件时生效。
        return () -> rows.stream().peek(row -> {
            try {
                Thread.sleep(700);
            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
            }
        }).iterator();
    }

    private record Ticket(String id, long expires, AtomicBoolean started, AtomicBoolean cancelled) {}
}
