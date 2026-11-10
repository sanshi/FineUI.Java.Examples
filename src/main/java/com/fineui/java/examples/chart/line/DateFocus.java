package com.fineui.java.examples.chart.line;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.DatePicker;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/date-focus")
public class DateFocus extends PageBase {
    Chart ChartDateFocus;
    ToolbarText ToolbarTextChartScope;
    DatePicker dpFocus;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            dpFocus.setText("2026-09-01");
            var rows = ChartInteractionData.dailyFocus(ChartInteractionData.FIRST_DATE);
            ChartDateFocus.setDataSource(rows);
            ChartDateFocus.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.visitFocusSummary(ChartInteractionData.FIRST_DATE));
        }
    }

    public void ChartDateFocus_PointClick(Object sender, ChartPointEventArgs e) {
        String dataKey = e.getDataKey();
        if ("amount".equals(e.getSeriesKey()) && ChartInteractionData.findVisit(dataKey) != null) {
            dpFocus.setText(dataKey);
            var rows = ChartInteractionData.dailyFocus(dataKey);
            ChartDateFocus.setDataSource(rows);
            ChartDateFocus.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.visitFocusSummary(dataKey));
        }
    }

    public void btnFocus_Click(Object sender, EventArgs e) {
        String date = dpFocus.getText();
        var rows = ChartInteractionData.dailyFocus(date);
        ChartDateFocus.setDataSource(rows);
        ChartDateFocus.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.visitFocusSummary(date));
    }
}
