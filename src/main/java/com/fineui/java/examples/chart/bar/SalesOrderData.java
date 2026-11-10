package com.fineui.java.examples.chart.bar;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class SalesOrderData {
    private static final List<Map<String, Object>> ORDERS = List.of(
            Map.of("month", "2026-04", "number", "SO-401", "customer", "华东门店", "amount", 2650),
            Map.of("month", "2026-04", "number", "SO-402", "customer", "北区经销", "amount", 3380),
            Map.of("month", "2026-04", "number", "SO-403", "customer", "海滨商贸", "amount", 2200),
            Map.of("month", "2026-05", "number", "SO-501", "customer", "南区直营", "amount", 4920),
            Map.of("month", "2026-05", "number", "SO-502", "customer", "华东门店", "amount", 3650),
            Map.of("month", "2026-05", "number", "SO-503", "customer", "北区经销", "amount", 3850),
            Map.of("month", "2026-06", "number", "SO-601", "customer", "西区门店", "amount", 2860),
            Map.of("month", "2026-06", "number", "SO-602", "customer", "海滨商贸", "amount", 4140),
            Map.of("month", "2026-06", "number", "SO-603", "customer", "南区直营", "amount", 3180),
            Map.of("month", "2026-07", "number", "SO-701", "customer", "华东门店", "amount", 5800),
            Map.of("month", "2026-07", "number", "SO-702", "customer", "西区门店", "amount", 3620),
            Map.of("month", "2026-07", "number", "SO-703", "customer", "北区经销", "amount", 4610),
            Map.of("month", "2026-08", "number", "SO-801", "customer", "海滨商贸", "amount", 4500),
            Map.of("month", "2026-08", "number", "SO-802", "customer", "北区经销", "amount", 3480),
            Map.of("month", "2026-08", "number", "SO-803", "customer", "南区直营", "amount", 3730),
            Map.of("month", "2026-09", "number", "SO-901", "customer", "华东门店", "amount", 6850),
            Map.of("month", "2026-09", "number", "SO-902", "customer", "西区门店", "amount", 4050),
            Map.of("month", "2026-09", "number", "SO-903", "customer", "南区直营", "amount", 4920));

    private static final List<String> RECENT_MONTHS = ORDERS.stream()
            .map(row -> (String) row.get("month")).distinct().sorted(Comparator.reverseOrder()).limit(2).toList();

    static List<Map<String, Object>> months(boolean recent) {
        Map<String, Integer> totals = new LinkedHashMap<>();
        for (Map<String, Object> order : orders(null, recent)) {
            String month = (String) order.get("month");
            totals.merge(month, (Integer) order.get("amount"), Integer::sum);
        }
        return totals.entrySet().stream().<Map<String, Object>>map(entry ->
                Map.of("month", entry.getKey(), "category", Integer.parseInt(entry.getKey().substring(5)) + " 月",
                        "amount", entry.getValue())).toList();
    }

    static boolean hasMonth(String month) {
        return ORDERS.stream().anyMatch(row -> row.get("month").equals(month));
    }

    static List<Map<String, Object>> orders(String month, boolean recent) {
        return ORDERS.stream()
                .filter(row -> !recent || RECENT_MONTHS.contains(row.get("month")))
                .filter(row -> month == null || row.get("month").equals(month))
                .toList();
    }

    static String orderScope(String month, boolean recent, int count) {
        String range = recent ? "最近两个月" : "全部月份";
        if (month != null) {
            range = month;
        }
        return range + " · " + count + " 笔订单";
    }
}
