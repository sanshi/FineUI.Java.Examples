package com.fineui.java.examples.chart;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.IntStream;

public final class ChartInteractionData {
    public static final String FIRST_DATE = "2026-09-01";
    public static final String LAST_DATE = "2026-09-12";
    private static final LocalDate FIRST_DAY = LocalDate.parse(FIRST_DATE);
    private static final DateTimeFormatter DAY_LABEL = DateTimeFormatter.ofPattern("MM-dd");

    private static final List<MonthlyValues> REGIONS = List.of(
            new MonthlyValues("east", "华东", 6800, 7400, 7100, 8900, 9200, 10100),
            new MonthlyValues("north", "华北", 5400, 6200, 5800, 7100, 7700, 8200),
            new MonthlyValues("south", "华南", 5900, 6300, 6900, 7200, 7900, 8800)
    );
    private static final Map<String, List<ChartRow>> CITIES = Map.of(
            "east", List.of(
                    new ChartRow("shanghai", "上海", 21800),
                    new ChartRow("suzhou", "苏州", 14600),
                    new ChartRow("hangzhou", "杭州", 13100)
            ),
            "north", List.of(
                    new ChartRow("beijing", "北京", 17100),
                    new ChartRow("tianjin", "天津", 12200),
                    new ChartRow("jinan", "济南", 11100)
            ),
            "south", List.of(
                    new ChartRow("guangzhou", "广州", 18200),
                    new ChartRow("shenzhen", "深圳", 14900),
                    new ChartRow("foshan", "佛山", 9900)
            )
    );
    private static final int[] VISITS = { 1120, 1240, 1180, 1390, 1480, 980, 890, 1410, 1520, 1470, 1660, 1570 };
    private static final int[] CONVERSIONS = { 58, 71, 64, 82, 92, 41, 36, 84, 96, 87, 105, 99 };
    private static final List<MonthlyValues> CHANNELS = List.of(
            new MonthlyValues("search", "搜索", 2900, 3200, 3140, 3470, 3890, 4120),
            new MonthlyValues("direct", "直接访问", 1280, 1400, 1530, 1550, 1640, 1890),
            new MonthlyValues("referral", "外部链接", 920, 1010, 970, 1100, 1260, 1210),
            new MonthlyValues("campaign", "推广活动", 640, 950, 710, 1230, 1380, 1190)
    );

    private ChartInteractionData() {
    }

    public static List<ChartRow> regionTotals() {
        return totals(REGIONS);
    }

    public static List<ChartRow> channelTotals() {
        return totals(CHANNELS);
    }

    public static String regionName(String key) {
        return name(REGIONS, key);
    }

    public static String channelName(String key) {
        return name(CHANNELS, key);
    }

    public static List<ChartRow> regionTrend(String key) {
        return trend(REGIONS.stream().filter(region -> region.key().equals(key)).toList());
    }

    public static List<ChartRow> regionTrend(String[] keys) {
        List<String> selected = keys == null ? List.of() : Arrays.asList(keys);
        return trend(REGIONS.stream().filter(region -> selected.contains(region.key())).toList());
    }

    public static List<ChartRow> cityTotals(String regionKey) {
        return regionKey == null ? List.of() : CITIES.getOrDefault(regionKey, List.of());
    }

    public static List<ChartRow> channelTrend(String key) {
        return trend(CHANNELS.stream().filter(channel -> key == null || channel.key().equals(key)).toList());
    }

    public static List<ChartRow> dailyVisits(String start, String end) {
        LocalDate first = readDate(start);
        LocalDate last = readDate(end);
        if (first == null || last == null || first.isAfter(last)) {
            return null;
        }

        return IntStream.range(0, VISITS.length)
                .filter(index -> {
                    LocalDate date = FIRST_DAY.plusDays(index);
                    return !date.isBefore(first) && !date.isAfter(last);
                })
                .mapToObj(index -> {
                    LocalDate date = FIRST_DAY.plusDays(index);
                    return new ChartRow(date.toString(), DAY_LABEL.format(date), VISITS[index]);
                })
                .toList();
    }

    public static String visitSummary(List<ChartRow> rows) {
        return rows.isEmpty() ? "所选日期内没有访问数据"
                : rows.size() + " 天 · 访问量 " + rows.stream().mapToInt(ChartRow::getAmount).sum();
    }

    public static String areaSummary(List<ChartRow> rows) {
        return rows.isEmpty() ? "请选择至少一个区域"
                : "所选区域销售额合计 " + rows.stream().mapToInt(ChartRow::getAmount).sum() + " 元";
    }

    public static VisitDetails findVisit(String key) {
        LocalDate date = readDate(key);
        if (date == null) {
            return null;
        }

        long index = ChronoUnit.DAYS.between(FIRST_DAY, date);
        if (index < 0 || index >= VISITS.length) {
            return null;
        }
        return new VisitDetails(VISITS[(int) index], CONVERSIONS[(int) index]);
    }

    public static List<ChartRow> regionThreshold(String minimum) {
        if (minimum == null || !minimum.matches("[0-9]+")) {
            return null;
        }

        try {
            int value = Integer.parseInt(minimum);
            return regionTotals().stream().filter(row -> row.getAmount() >= value)
                    .sorted(Comparator.comparingInt(ChartRow::getAmount).reversed()).toList();
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    public static String thresholdSummary(List<ChartRow> rows) {
        if (rows == null) {
            return "请输入非负整数金额";
        }
        return rows.isEmpty() ? "没有达到门槛的区域" : "符合门槛的区域：" + rows.size() + " 个";
    }

    public static List<ChartRow> dailyMetric(String metric) {
        var rows = dailyVisits(FIRST_DATE, LAST_DATE);
        if (!"conversions".equals(metric)) {
            return rows;
        }
        return IntStream.range(0, rows.size())
                .mapToObj(index -> new ChartRow(rows.get(index).getKey(), rows.get(index).getCategory(), CONVERSIONS[index]))
                .toList();
    }

    public static String metricSummary(String metric, List<ChartRow> rows) {
        String name = "conversions".equals(metric) ? "转化量" : "访问量";
        return name + "合计：" + sum(rows);
    }

    public static List<Map<String, Object>> dailyFocus(String key) {
        return dailyVisits(FIRST_DATE, LAST_DATE).stream()
                .map(row -> Map.<String, Object>of("Key", row.getKey(), "Category", row.getCategory(),
                        "Amount", row.getAmount(), "Color", row.getKey().equals(key) ? "#d9480f" : ""))
                .toList();
    }

    public static String visitFocusSummary(String key) {
        var details = findVisit(key);
        return details == null ? "所选日期没有访问数据"
                : key + " · 访问量 " + details.visits() + " · 转化量 " + details.conversions();
    }

    public static List<ChartRow> areaAmounts(boolean cumulative) {
        var rows = trend(REGIONS);
        if (!cumulative) {
            return rows;
        }

        // 截至当月包含之前各月。比如 4 月为 18100，5 月的累计值再加上 5 月的 19900。
        int total = 0;
        var result = new ArrayList<ChartRow>();
        for (ChartRow row : rows) {
            total += row.getAmount();
            result.add(new ChartRow(row.getKey(), row.getCategory(), total));
        }
        return result;
    }

    public static String areaModeSummary(boolean cumulative) {
        return cumulative ? "统计口径：截至当月累计" : "统计口径：本月金额";
    }

    public static List<ChartRow> channelDistribution(String month) {
        if ("all".equals(month)) {
            return channelTotals();
        }

        int index = channelTrend(null).stream().map(ChartRow::getKey).toList().indexOf(month);
        return index < 0 ? List.of() : CHANNELS.stream()
                .map(channel -> new ChartRow(channel.key(), channel.name(), channel.values()[index])).toList();
    }

    public static String distributionSummary(String month, List<ChartRow> rows) {
        String range = "all".equals(month) ? "全部月份" : channelTrend(null).stream()
                .filter(row -> row.getKey().equals(month)).map(ChartRow::getCategory).findFirst().orElse("");
        return range + " · 总访问量 " + sum(rows);
    }

    public static String channelDetailsSummary(String key, List<ChartRow> rows) {
        return key == null ? "请选择一个渠道" : channelName(key) + " · 六个月访问量 " + sum(rows);
    }

    private static int sum(List<ChartRow> rows) {
        return rows.stream().mapToInt(ChartRow::getAmount).sum();
    }

    private static LocalDate readDate(String value) {
        if (value == null) {
            return null;
        }
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException ignored) {
            return null;
        }
    }

    private static String name(List<MonthlyValues> source, String key) {
        return source.stream().filter(item -> item.key().equals(key)).map(MonthlyValues::name).findFirst().orElse(null);
    }

    private static List<ChartRow> totals(List<MonthlyValues> source) {
        return source.stream()
                .map(item -> new ChartRow(item.key(), item.name(), Arrays.stream(item.values()).sum()))
                .toList();
    }

    private static List<ChartRow> trend(List<MonthlyValues> selected) {
        if (selected.isEmpty()) {
            return List.of();
        }
        return IntStream.range(0, 6).mapToObj(index -> {
            int month = index + 4;
            int total = selected.stream().mapToInt(item -> item.values()[index]).sum();
            return new ChartRow(String.format(Locale.ROOT, "2026-%02d", month), month + " 月", total);
        }).toList();
    }

    private record MonthlyValues(String key, String name, int... values) {
    }

    public static final class ChartRow {
        private final String key;
        private final String category;
        private final int amount;

        private ChartRow(String key, String category, int amount) {
            this.key = key;
            this.category = category;
            this.amount = amount;
        }

        public String getKey() {
            return key;
        }

        public String getCategory() {
            return category;
        }

        public int getAmount() {
            return amount;
        }
    }

    public record VisitDetails(int visits, int conversions) {
        public String rate() {
            return String.format(Locale.ROOT, "%.1f%%", conversions * 100.0 / visits);
        }
    }
}
