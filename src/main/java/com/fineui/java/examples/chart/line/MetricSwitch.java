package com.fineui.java.examples.chart.line;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.RadioButtonList;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/metric-switch")
public class MetricSwitch extends PageBase {
    Chart ChartMetricTrend;
    ToolbarText ToolbarTextChartScope;
    RadioButtonList rblMetric;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = ChartInteractionData.dailyMetric("visits");
            ChartMetricTrend.setDataSource(rows);
            ChartMetricTrend.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.metricSummary("visits", rows));
        }
    }

    public void rblMetric_SelectedIndexChanged(Object sender, EventArgs e) {
        String metric = rblMetric.getSelectedValue();
        var rows = ChartInteractionData.dailyMetric(metric);
        ChartMetricTrend.setDataSource(rows);
        ChartMetricTrend.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.metricSummary(metric, rows));
    }
}
