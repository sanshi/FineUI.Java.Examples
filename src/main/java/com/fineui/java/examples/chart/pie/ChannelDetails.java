package com.fineui.java.examples.chart.pie;

import java.util.List;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/channel-details")
public class ChannelDetails extends PageBase {
    Chart ChartChannelDetails;
    ToolbarText ToolbarTextChartScope;
    Grid GridChannelMonths;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = ChartInteractionData.channelTotals();
            ChartChannelDetails.setDataSource(rows);
            ChartChannelDetails.dataBind();
            GridChannelMonths.setDataSource(List.of());
            GridChannelMonths.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.channelDetailsSummary(null, null));
        }
    }

    public void ChartChannelDetails_PointClick(Object sender, ChartPointEventArgs e) {
        String dataKey = e.getDataKey();
        if ("amount".equals(e.getSeriesKey()) && ChartInteractionData.channelName(dataKey) != null) {
            var rows = ChartInteractionData.channelTrend(dataKey);
            GridChannelMonths.setDataSource(rows);
            GridChannelMonths.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.channelDetailsSummary(dataKey, rows));
        }
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        var rows = List.<ChartInteractionData.ChartRow>of();
        GridChannelMonths.setDataSource(rows);
        GridChannelMonths.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.channelDetailsSummary(null, rows));
    }
}
