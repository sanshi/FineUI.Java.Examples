package com.fineui.java.examples.chart.line;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.RadioButtonList;
import com.fineui.java.examples.chart.data.DailyVisitData;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

@FineUIPage("chart/line/metric-switch")
public class MetricSwitch extends PageBase {
    Chart ChartMetricTrend;
    ToolbarText ToolbarTextChartScope;
    RadioButtonList rblMetric;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = dailyMetric("visits");
            ChartMetricTrend.setDataSource(rows);
            ChartMetricTrend.dataBind();
            ToolbarTextChartScope.setText(metricSummary("visits", rows));
        }
    }

    public void rblMetric_SelectedIndexChanged(Object sender, EventArgs e) {
        String metric = rblMetric.getSelectedValue();
        var rows = dailyMetric(metric);
        ChartMetricTrend.setDataSource(rows);
        ChartMetricTrend.dataBind();
        ToolbarTextChartScope.setText(metricSummary(metric, rows));
    }

    private static List<ChartRow> dailyMetric(String metric) {
        var rows = DailyVisitData.dailyVisits(DailyVisitData.FIRST_DATE, DailyVisitData.LAST_DATE);
        if (!"conversions".equals(metric)) {
            return rows;
        }
        return rows.stream()
                .map(row -> new ChartRow(row.getKey(), row.getCategory(), DailyVisitData.findVisit(row.getKey()).conversions()))
                .toList();
    }

    private static String metricSummary(String metric, List<ChartRow> rows) {
        String name = "conversions".equals(metric) ? "转化量" : "访问量";
        return name + "合计：" + rows.stream().mapToInt(ChartRow::getAmount).sum();
    }
}
