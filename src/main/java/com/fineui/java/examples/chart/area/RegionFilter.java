package com.fineui.java.examples.chart.area;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.CheckBoxList;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/area/region-filter")
public class RegionFilter extends PageBase {
    CheckBoxList cblRegions;
    Chart ChartAreaSales;
    ToolbarText ToolbarTextChartScope;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindRegions(cblRegions.getSelectedValueArray());
        }
    }

    private void bindRegions(String[] regionKeys) {
        var totals = ChartInteractionData.regionTrend(regionKeys);
        ChartAreaSales.setDataSource(totals);
        ChartAreaSales.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.areaSummary(totals));
    }

    public void cblRegions_SelectedIndexChanged(Object sender, EventArgs e) {
        bindRegions(cblRegions.getSelectedValueArray());
    }
}
