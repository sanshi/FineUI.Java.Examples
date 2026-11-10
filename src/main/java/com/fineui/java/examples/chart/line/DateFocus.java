package com.fineui.java.examples.chart.line;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.DatePicker;
import com.fineui.java.examples.chart.data.DailyVisitData;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import java.util.Map;

@FineUIPage("chart/line/date-focus")
public class DateFocus extends PageBase {
    Chart ChartDateFocus;
    ToolbarText ToolbarTextChartScope;
    DatePicker dpFocus;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            dpFocus.setText("2026-09-01");
            var rows = dailyFocus(DailyVisitData.FIRST_DATE);
            ChartDateFocus.setDataSource(rows);
            ChartDateFocus.dataBind();
            ToolbarTextChartScope.setText(visitFocusSummary(DailyVisitData.FIRST_DATE));
        }
    }

    public void ChartDateFocus_PointClick(Object sender, ChartPointEventArgs e) {
        String dataKey = e.getDataKey();
        if ("amount".equals(e.getSeriesKey()) && DailyVisitData.findVisit(dataKey) != null) {
            dpFocus.setText(dataKey);
            var rows = dailyFocus(dataKey);
            ChartDateFocus.setDataSource(rows);
            ChartDateFocus.dataBind();
            ToolbarTextChartScope.setText(visitFocusSummary(dataKey));
        }
    }

    public void btnFocus_Click(Object sender, EventArgs e) {
        String date = dpFocus.getText();
        var rows = dailyFocus(date);
        ChartDateFocus.setDataSource(rows);
        ChartDateFocus.dataBind();
        ToolbarTextChartScope.setText(visitFocusSummary(date));
    }

    private static List<Map<String, Object>> dailyFocus(String key) {
        return DailyVisitData.dailyVisits(DailyVisitData.FIRST_DATE, DailyVisitData.LAST_DATE).stream()
                .map(row -> Map.<String, Object>of("Key", row.getKey(), "Category", row.getCategory(),
                        "Amount", row.getAmount(), "Color", row.getKey().equals(key) ? "#d9480f" : ""))
                .toList();
    }

    private static String visitFocusSummary(String key) {
        var details = DailyVisitData.findVisit(key);
        return details == null ? "所选日期没有访问数据"
                : key + " · 访问量 " + details.visits() + " · 转化量 " + details.conversions();
    }
}
