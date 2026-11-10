package com.fineui.java.examples.chart.bar;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/stack-normalization")
public class StackNormalization extends PageBase {
    Chart ChartBarStackNormalization;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarStackNormalization.setDataSource(getRows());
            ChartBarStackNormalization.dataBind();
        }
    }

    private static List<Map<String, Object>> getRows() {
        String[] categories = { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" };
        String[] fields = { "direct", "mailAd", "affiliateAd", "videoAd", "searchEngine" };
        int[][] visitsByDay = {
            { 100, 320, 220, 150, 820 },
            { 302, 132, 182, 212, 832 },
            { 301, 101, 191, 201, 901 },
            { 334, 134, 234, 154, 934 },
            { 390, 90, 290, 190, 1290 },
            { 330, 230, 330, 330, 1330 },
            { 320, 210, 310, 410, 1320 }
        };
        var rows = new ArrayList<Map<String, Object>>();
        for (int day = 0; day < categories.length; day++) {
            var row = new LinkedHashMap<String, Object>();
            row.put("category", categories[day]);
            int[] counts = visitsByDay[day];
            int total = Arrays.stream(counts).sum();
            // 每段用原始比例参与堆叠，例如 100 / 1610，显示时才四舍五入为 6.2%。
            for (int index = 0; index < fields.length; index++) {
                double share = total > 0 ? (double) counts[index] / total : 0;
                row.put(fields[index], share);
                row.put(fields[index] + "Label", percent(share));
            }
            rows.add(row);
        }
        return rows;
    }

    private static String percent(double value) {
        long tenths = Math.round(value * 1000);
        return BigDecimal.valueOf(tenths, 1).stripTrailingZeros().toPlainString() + "%";
    }
}
