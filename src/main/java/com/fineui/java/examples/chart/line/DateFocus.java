package com.fineui.java.examples.chart.line;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.DatePicker;
import com.fineui.java.examples.chart.data.DailyVisitData;
import com.fineui.java.examples.code.PageBase;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@FineUIPage("chart/line/date-focus")
public class DateFocus extends PageBase {
    Chart ChartDateFocus;
    ToolbarText ToolbarTextChartScope;
    DatePicker dpFocus;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            dpFocus.setText(DailyVisitData.FIRST_DATE);
            bindDateFocus(DailyVisitData.FIRST_DATE);
        }
    }

    public void ChartDateFocus_PointClick(Object sender, ChartPointEventArgs e) {
        String pointId = e.getPointID();
        if (DailyVisitData.findVisit(pointId) != null) {
            dpFocus.setText(pointId);
            bindDateFocus(pointId);
        }
    }

    public void dpFocus_TextChanged(Object sender, EventArgs e) {
        bindDateFocus(dpFocus.getText());
    }

    private void bindDateFocus(String date) {
        var rows = dailyFocus(date);
        ChartDateFocus.setDataSource(rows);
        ChartDateFocus.dataBind();
        ToolbarTextChartScope.setText(visitFocusSummary(date));
    }

    private static List<Map<String, Object>> dailyFocus(String key) {
        return DailyVisitData.dailyVisits(DailyVisitData.FIRST_DATE, DailyVisitData.LAST_DATE).stream()
                .map(row -> {
                    Map<String, Object> point = new LinkedHashMap<>();
                    point.put("Id", row.getId());
                    point.put("Category", row.getCategory());
                    point.put("Amount", row.getAmount());
                    // 只在选中的日期显示标记和数值，其余日期的访问趋势由主折线保留。
                    boolean selected = row.getId().equals(key);
                    point.put("FocusAmount", selected ? row.getAmount() : null);
                    point.put("Color", selected ? "#d9480f" : "");
                    return point;
                })
                .toList();
    }

    private static String visitFocusSummary(String key) {
        var details = DailyVisitData.findVisit(key);
        return details == null ? "所选日期没有访问数据"
                : key + " · 访问量 " + details.visits() + " · 转化量 " + details.conversions();
    }
}
