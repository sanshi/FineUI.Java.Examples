package com.fineui.java.examples.gridexport;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fineui.java.exporting.ExcelEngine;
import com.fineui.java.exporting.ExcelExportOptions;
import com.fineui.java.exporting.ExcelExporter;
import com.fineui.java.exporting.ExcelProfile;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/** 下载以独立 POST 返回附件，表格回发和普通页面启动无需初始化引擎。 */
@RestController
public final class ExcelExampleDownload {
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final Pattern EDIT = Pattern.compile("Inputs\\[([0-9]+)]");
    private static final String TICKET = ExcelExampleDownload.class.getName() + ".ticket";
    private static final long TICKET_MILLIS = 90_000;

    @PostMapping("/grid-export/download")
    public void download(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Ticket ticket = null;
        try {
            String scenario = parameter(request, "scenario");
            String customer = parameter(request, "customer");
            String sort = parameter(request, "sort");
            String scope = parameter(request, "scope");
            String variant = parameter(request, "variant");
            int page = integer(parameter(request, "pageIndex"), 0);
            if (!ExcelExampleData.SCENARIOS.contains(scenario) || !Set.of("C001", "C002").contains(customer)
                    || !Set.of("id", "amount").contains(sort) || !Set.of("current", "all", "row").contains(scope)
                    || !Set.of("", "tax", "empty", "query", "rows", "bytes").contains(variant)
                    || page < 0 || page > 2) {
                throw new IllegalArgumentException("导出参数无效。");
            }

            if (scenario.equals("ExistingFile")) {
                existingFile(response);
                return;
            }

            if (StudentExcelExport.matches(scenario)) {
                StudentExcelExport.download(scenario, scope, request.getParameterValues("ColumnIds"), response);
                return;
            }

            ExcelEngine engine = chooseEngine(scenario, parameter(request, "engine"));
            boolean edits = scenario.equals("NativeInputs") || scenario.equals("EditedRows");
            boolean singleRow = scenario.equals("RowCommand") || scenario.equals("RowDoubleClick");
            if ((edits && !scope.equals("current")) || singleRow != scope.equals("row")) {
                throw new IllegalArgumentException("本页不支持该导出范围。");
            }

            byte[] picture = scenario.equals("Images") ? pictureBytes() : null;
            String[] columnIds = request.getParameterValues("ColumnIds");
            var profile = new ExcelProfile<>(ExcelExampleData.rules(scenario, variant, picture));
            var plan = profile.resolve(columnIds == null ? List.of() : List.of(columnIds));

            List<Map<String, Object>> rows = ExcelExampleData.query(scenario, customer, sort, variant);
            if (singleRow) {
                int rowId = integer(parameter(request, "rowId"), 0);
                // 只接受行 ID，再从已授权的查询结果中选出单条记录。
                rows = rows.stream().filter(row -> (int) row.get("Id") == rowId).toList();
                if (rows.isEmpty()) {
                    problem(response, 404, "找不到可导出的记录。");
                    return;
                }
            } else if (scope.equals("current")) {
                rows = ExcelExampleData.page(rows, page);
            }

            if (edits) {
                applyDraft(request, rows, scenario.equals("NativeInputs"));
            }
            if (scenario.equals("RowNumbers")) {
                int start = scope.equals("current") && variant.equals("query") ? page * ExcelExampleData.PAGE_SIZE : 0;
                ExcelExampleData.numberRows(rows, start);
            }

            var options = ExcelExportOptions.builder().engine(engine)
                    .fileName(engine == ExcelEngine.POI ? "订单-POI.xlsx" : "订单-fastexcel.xlsx");
            if (scenario.equals("ExportLimits") && variant.equals("rows")) {
                options.maxRows(2);
            }
            if (scenario.equals("ExportLimits") && variant.equals("bytes")) {
                options.maxFileBytes(200);
            }

            if (scenario.equals("Cancellation")) {
                Ticket candidate = findTicket(request);
                if (candidate == null || !candidate.started().compareAndSet(false, true)) {
                    problem(response, 409, "导出票据已过期，请重新开始。");
                    return;
                }
                ticket = candidate;
                ExcelExporter.export(readSlowly(rows), plan, options.build(), response, candidate.cancelled()::get);
            } else {
                ExcelExporter.export(rows, plan, options.build(), response);
            }
        } catch (IllegalArgumentException error) {
            if (response.isCommitted()) {
                throw error;
            }
            problem(response, 400, error.getMessage());
        } finally {
            if (ticket != null) {
                releaseTicket(request.getSession(false), ticket);
            }
        }
    }

    @PostMapping("/grid-export/download/prepare")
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

    @PostMapping("/grid-export/download/cancel")
    public void cancel(HttpServletRequest request, HttpServletResponse response) {
        Ticket ticket = findTicket(request);
        if (ticket != null) {
            ticket.cancelled().set(true);
        }
        response.setStatus(204);
    }

    private static ExcelEngine chooseEngine(String scenario, String key) {
        if (scenario.equals("EngineComparison") || scenario.equals("Images")) {
            return switch (key) {
                case "poi" -> ExcelEngine.POI;
                case "fastexcel" -> ExcelEngine.FASTEXCEL;
                default -> throw new IllegalArgumentException("请选择 Apache POI 或 fastexcel。");
            };
        }
        return scenario.equals("BasicFastExcel") ? ExcelEngine.FASTEXCEL : ExcelEngine.POI;
    }

    private static String parameter(HttpServletRequest request, String key) {
        String value = request.getParameter(key);
        return value == null ? "" : value;
    }

    private static int integer(String value, int fallback) {
        return value.isEmpty() ? fallback : Integer.parseInt(value);
    }

    private static void applyDraft(HttpServletRequest request, List<Map<String, Object>> rows, boolean nativeInput) {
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
                    || (nativeInput && value.stripTrailingZeros().scale() > 0)
                    || edits.put(Integer.parseInt(match.group(1)), value) != null) {
                throw new IllegalArgumentException("存在重复或超出范围的编辑值。");
            }
        }

        for (var row : rows) {
            BigDecimal value = edits.remove((int) row.get("Id"));
            if (value != null) {
                row.put(nativeInput ? "Quantity" : "Amount", nativeInput ? value.intValueExact() : value);
            }
        }
        if (!edits.isEmpty()) {
            throw new IllegalArgumentException("存在不属于当前页的编辑值。");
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

    private static byte[] pictureBytes() throws IOException {
        try (InputStream input = new ClassPathResource("static/res/images/16/1.png").getInputStream()) {
            return input.readAllBytes();
        }
    }

    private static void existingFile(HttpServletResponse response) throws IOException {
        var menu = new ClassPathResource("static/res/menu.xml");
        response.setContentType("text/xml");
        response.setHeader("Content-Disposition", ContentDisposition.attachment()
                .filename("示例菜单.xml", StandardCharsets.UTF_8).build().toString());
        response.setContentLengthLong(menu.contentLength());
        try (InputStream input = menu.getInputStream()) {
            input.transferTo(response.getOutputStream());
        }
    }

    private static void problem(HttpServletResponse response, int status, String message) throws IOException {
        response.setStatus(status);
        response.setContentType("application/problem+json");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        JSON.writeValue(response.getOutputStream(), Map.of("status", status, "title", message));
    }

    private record Ticket(String id, long expires, AtomicBoolean started, AtomicBoolean cancelled) {}
}
