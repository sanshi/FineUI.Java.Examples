package com.fineui.java.examples.chart.line;

import java.util.Locale;

import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.Window;
import com.fineui.java.examples.chart.data.DailyVisitData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/point-details")
public class PointDetails extends PageBase {
    Chart ChartDailyVisits;
    Window WindowVisitDetails;
    Label labVisitDate;
    Label labVisitCount;
    Label labConversionCount;
    Label labConversionRate;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartDailyVisits.setDataSource(DailyVisitData.dailyVisits(DailyVisitData.FIRST_DATE, DailyVisitData.LAST_DATE));
            ChartDailyVisits.dataBind();
        }
    }

    public void ChartDailyVisits_PointClick(Object sender, ChartPointEventArgs e) {
        var details = DailyVisitData.findVisit(e.getPointID());
        if (details == null) {
            return;
        }

        labVisitDate.setText("日期：" + e.getPointID());
        labVisitCount.setText("访问量：" + details.visits());
        labConversionCount.setText("转化量：" + details.conversions());
        String rate = String.format(Locale.ROOT, "%.1f%%", details.conversions() * 100.0 / details.visits());
        labConversionRate.setText("转化率：" + rate);
        WindowVisitDetails.show();
    }
}
