package com.fineui.java.examples.chart.pie;

import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/trend-link")
public class TrendLink extends PageBase {
    Chart ChartChannels;
    Chart ChartChannelTrend;
    ToolbarText ToolbarTextChartScope;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartChannels.setDataSource(ChartInteractionData.channelTotals());
            ChartChannels.dataBind();
            bindTrend(null);
        }
    }

    private void bindTrend(String channelKey) {
        String channel = channelKey == null ? "全部渠道" : ChartInteractionData.channelName(channelKey);
        if (channel == null) {
            return;
        }

        ChartChannelTrend.setDataSource(ChartInteractionData.channelTrend(channelKey));
        ChartChannelTrend.dataBind();
        ToolbarTextChartScope.setText(channel + " · 月度访问趋势");
    }

    public void ChartChannels_PointClick(Object sender, ChartPointEventArgs e) {
        bindTrend(e.getDataKey());
    }

    public void btnAllChannels_Click(Object sender, EventArgs e) {
        bindTrend(null);
    }
}
