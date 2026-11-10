package com.fineui.java.examples.chart.pie;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/month-filter")
public class MonthFilter extends PageBase {
    Chart ChartChannelMonth;
    ToolbarText ToolbarTextChartScope;
    DropDownList ddlMonth;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = ChartInteractionData.channelDistribution("all");
            ChartChannelMonth.setDataSource(rows);
            ChartChannelMonth.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.distributionSummary("all", rows));
        }
    }

    public void ddlMonth_SelectedIndexChanged(Object sender, EventArgs e) {
        String month = ddlMonth.getSelectedValue();
        var rows = ChartInteractionData.channelDistribution(month);
        if (!rows.isEmpty()) {
            ChartChannelMonth.setDataSource(rows);
            ChartChannelMonth.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.distributionSummary(month, rows));
        }
    }
}
