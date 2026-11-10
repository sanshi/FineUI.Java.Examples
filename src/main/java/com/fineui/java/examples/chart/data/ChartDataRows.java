package com.fineui.java.examples.chart.data;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.IntStream;

public final class ChartDataRows {
    private ChartDataRows() {
    }

    static String name(List<MonthlyValues> source, String key) {
        return source.stream().filter(item -> item.key().equals(key)).map(MonthlyValues::name).findFirst().orElse(null);
    }

    static List<ChartRow> totals(List<MonthlyValues> source) {
        return source.stream()
                .map(item -> new ChartRow(item.key(), item.name(), Arrays.stream(item.values()).sum()))
                .toList();
    }

    static List<ChartRow> trend(List<MonthlyValues> selected) {
        if (selected.isEmpty()) {
            return List.of();
        }
        return IntStream.range(0, 6).mapToObj(index -> {
            int month = index + 4;
            int total = selected.stream().mapToInt(item -> item.values()[index]).sum();
            return new ChartRow(String.format(Locale.ROOT, "2026-%02d", month), month + " 月", total);
        }).toList();
    }

    record MonthlyValues(String key, String name, int... values) {
    }

    public static final class ChartRow {
        private final String key;
        private final String category;
        private final int amount;

        public ChartRow(String key, String category, int amount) {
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
}
