package com.fineui.java.examples.chart.bar;

import com.fineui.java.core.GridRowEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.data.RegionSalesData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/grid-to-chart")
public class GridToChart extends PageBase {
    Grid GridRegions;
    Chart ChartRegionMonths;
    ToolbarText ToolbarTextChartScope;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            GridRegions.setDataSource(RegionSalesData.regionTotals());
            GridRegions.dataBind();
            bindRegion("east");
        }
    }

    private void bindRegion(String regionKey) {
        String region = RegionSalesData.regionName(regionKey);
        if (region == null) {
            return;
        }

        ChartRegionMonths.setDataSource(RegionSalesData.regionTrend(regionKey));
        ChartRegionMonths.dataBind();
        ToolbarTextChartScope.setText(region + " · 月度销售额");
    }

    public void GridRegions_RowClick(Object sender, GridRowEventArgs e) {
        bindRegion(e.getRowID());
    }
}
