package com.fineui.java.examples.chart.pie;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.examples.chart.data.ChannelVisitData;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

@FineUIPage("chart/pie/month-filter")
public class MonthFilter extends PageBase {
    Chart ChartChannelMonth;
    ToolbarText ToolbarTextChartScope;
    DropDownList ddlMonth;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = ChannelVisitData.channelTotals();
            ChartChannelMonth.setDataSource(rows);
            ChartChannelMonth.dataBind();
            ToolbarTextChartScope.setText(distributionSummary("all", rows));
        }
    }

    public void ddlMonth_SelectedIndexChanged(Object sender, EventArgs e) {
        String month = ddlMonth.getSelectedValue();
        var rows = "all".equals(month) ? ChannelVisitData.channelTotals() : ChannelVisitData.channelTotals(month);
        if (!rows.isEmpty()) {
            ChartChannelMonth.setDataSource(rows);
            ChartChannelMonth.dataBind();
            ToolbarTextChartScope.setText(distributionSummary(month, rows));
        }
    }

    private static String distributionSummary(String month, List<ChartRow> rows) {
        String range = "all".equals(month) ? "全部月份" : ChannelVisitData.channelTrend(null).stream()
                .filter(row -> row.getKey().equals(month)).map(ChartRow::getCategory).findFirst().orElse("");
        return range + " · 总访问量 " + rows.stream().mapToInt(ChartRow::getAmount).sum();
    }
}
