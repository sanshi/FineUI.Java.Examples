package com.fineui.java.examples.chart.data;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.IntStream;

import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

public final class DailyVisitData {
    private DailyVisitData() {
    }

    public static final String FIRST_DATE = "2026-09-01";

    public static final String LAST_DATE = "2026-09-12";

    private static final LocalDate FIRST_DAY = LocalDate.parse(FIRST_DATE);

    private static final DateTimeFormatter DAY_LABEL = DateTimeFormatter.ofPattern("MM-dd");

    private static final int[] VISITS = { 1120, 1240, 1180, 1390, 1480, 980, 890, 1410, 1520, 1470, 1660, 1570 };

    private static final int[] CONVERSIONS = { 58, 71, 64, 82, 92, 41, 36, 84, 96, 87, 105, 99 };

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

    public record VisitDetails(int visits, int conversions) {
    }
}
