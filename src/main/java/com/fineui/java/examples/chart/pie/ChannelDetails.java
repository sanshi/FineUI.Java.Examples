package com.fineui.java.examples.chart.pie;

import java.util.List;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.chart.data.ChannelVisitData;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

@FineUIPage("chart/pie/channel-details")
public class ChannelDetails extends PageBase {
    Chart ChartChannelDetails;
    ToolbarText ToolbarTextChartScope;
    Grid GridChannelMonths;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = ChannelVisitData.channelTotals();
            ChartChannelDetails.setDataSource(rows);
            ChartChannelDetails.dataBind();
            GridChannelMonths.setDataSource(List.of());
            GridChannelMonths.dataBind();
            ToolbarTextChartScope.setText(channelDetailsSummary(null, null));
        }
    }

    public void ChartChannelDetails_PointClick(Object sender, ChartPointEventArgs e) {
        String pointId = e.getPointID();
        if ("amount".equals(e.getSeriesKey()) && ChannelVisitData.channelName(pointId) != null) {
            var rows = ChannelVisitData.channelTrend(pointId);
            GridChannelMonths.setDataSource(rows);
            GridChannelMonths.dataBind();
            ToolbarTextChartScope.setText(channelDetailsSummary(pointId, rows));
        }
    }

    public void btnClear_Click(Object sender, EventArgs e) {
        var rows = List.<ChartRow>of();
        GridChannelMonths.setDataSource(rows);
        GridChannelMonths.dataBind();
        ToolbarTextChartScope.setText(channelDetailsSummary(null, rows));
    }

    private static String channelDetailsSummary(String key, List<ChartRow> rows) {
        return key == null ? "请选择一个渠道" : ChannelVisitData.channelName(key) + " · 六个月访问量 " + rows.stream().mapToInt(ChartRow::getAmount).sum();
    }
}
