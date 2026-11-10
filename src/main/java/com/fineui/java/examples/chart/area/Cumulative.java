package com.fineui.java.examples.chart.area;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.CheckBox;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/area/cumulative")
public class Cumulative extends PageBase {
    Chart ChartCumulativeSales;
    ToolbarText ToolbarTextChartScope;
    CheckBox cbxCumulative;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = ChartInteractionData.areaAmounts(false);
            ChartCumulativeSales.setDataSource(rows);
            ChartCumulativeSales.dataBind();
            ToolbarTextChartScope.setText(ChartInteractionData.areaModeSummary(false));
        }
    }

    public void cbxCumulative_CheckedChanged(Object sender, EventArgs e) {
        boolean cumulative = cbxCumulative.isChecked();
        var rows = ChartInteractionData.areaAmounts(cumulative);
        ChartCumulativeSales.setDataSource(rows);
        ChartCumulativeSales.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.areaModeSummary(cumulative));
    }
}
