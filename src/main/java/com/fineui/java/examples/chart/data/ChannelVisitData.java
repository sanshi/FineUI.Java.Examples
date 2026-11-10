package com.fineui.java.examples.chart.data;

import static com.fineui.java.examples.chart.data.ChartDataRows.name;
import static com.fineui.java.examples.chart.data.ChartDataRows.totals;
import static com.fineui.java.examples.chart.data.ChartDataRows.trend;

import java.util.List;

import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;
import com.fineui.java.examples.chart.data.ChartDataRows.MonthlyValues;

public final class ChannelVisitData {
    private ChannelVisitData() {
    }

    private static final List<MonthlyValues> CHANNELS = List.of(
            new MonthlyValues("search", "搜索", 2900, 3200, 3140, 3470, 3890, 4120),
            new MonthlyValues("direct", "直接访问", 1280, 1400, 1530, 1550, 1640, 1890),
            new MonthlyValues("referral", "外部链接", 920, 1010, 970, 1100, 1260, 1210),
            new MonthlyValues("campaign", "推广活动", 640, 950, 710, 1230, 1380, 1190)
    );

    public static List<ChartRow> channelTotals() {
        return totals(CHANNELS);
    }

    public static String channelName(String key) {
        return name(CHANNELS, key);
    }

    public static List<ChartRow> channelTrend(String key) {
        return trend(CHANNELS.stream().filter(channel -> key == null || channel.key().equals(key)).toList());
    }

    public static List<ChartRow> channelTotals(String month) {
        int index = channelTrend(null).stream().map(ChartRow::getKey).toList().indexOf(month);
        return index < 0 ? List.of() : CHANNELS.stream()
                .map(channel -> new ChartRow(channel.key(), channel.name(), channel.values()[index])).toList();
    }

}
