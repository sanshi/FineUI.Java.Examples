package com.fineui.java.examples.chart.line;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.DatePicker;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/date-range")
public class DateRange extends PageBase {
    Chart ChartVisitRange;
    DatePicker dpVisitRange;
    ToolbarText ToolbarTextChartScope;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            dpVisitRange.setText(ChartInteractionData.FIRST_DATE + " - " + ChartInteractionData.LAST_DATE);
            bindVisits(ChartInteractionData.FIRST_DATE, ChartInteractionData.LAST_DATE);
        }
    }

    private void bindVisits(String start, String end) {
        var visits = ChartInteractionData.dailyVisits(start, end);
        if (visits == null) {
            // 保留上一次有效查询。例如开始日期为 9 月 8 日、结束日期为 9 月 3 日时只更新提示。
            ToolbarTextChartScope.setText("请选择有效日期，开始日期须早于或等于结束日期");
            return;
        }

        ChartVisitRange.setDataSource(visits);
        ChartVisitRange.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.visitSummary(visits));
    }

    public void dpVisitRange_TextChanged(Object sender, EventArgs e) {
        var start = dpVisitRange.getRangeStartDate();
        var end = dpVisitRange.getRangeEndDate();
        bindVisits(start == null ? null : start.toLocalDate().toString(),
                end == null ? null : end.toLocalDate().toString());
    }
}
