package com.fineui.java.examples.chart.bar;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/sales-threshold")
public class SalesThreshold extends PageBase {
    Chart ChartSalesThreshold;
    ToolbarText ToolbarTextChartScope;
    NumberBox nbxMinimum;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            nbxMinimum.setValue("0");
            var rows = ChartInteractionData.regionThreshold("0");
            ChartSalesThreshold.setDataSource(rows);
            ChartSalesThreshold.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.thresholdSummary(rows));
        }
    }

    public void btnFilter_Click(Object sender, EventArgs e) {
        String minimum = nbxMinimum.getValue();
        var rows = ChartInteractionData.regionThreshold(minimum);
        if (rows != null) {
            ChartSalesThreshold.setDataSource(rows);
            ChartSalesThreshold.dataBind();
        }
        ToolbarTextChartScope.setText(ChartInteractionData.thresholdSummary(rows));
    }
}
