package com.fineui.java.examples.chart.bar;

import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Button;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.ChartInteractionData;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/drill-down")
public class DrillDown extends PageBase {
    Chart ChartRegionSales;
    ToolbarText ToolbarTextChartScope;
    Button btnBack;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindRegionTotals();
        }
    }

    private void bindRegionTotals() {
        ChartRegionSales.setDataSource(ChartInteractionData.regionTotals());
        ChartRegionSales.dataBind();
        ToolbarTextChartScope.setText("各区域销售额");
        btnBack.setEnabled(false);
    }

    public void ChartRegionSales_PointClick(Object sender, ChartPointEventArgs e) {
        // 只有区域可继续钻取。上海等城市的键没有下一级数据，保留当前城市明细。
        var cities = ChartInteractionData.cityTotals(e.getDataKey());
        if (cities.isEmpty()) {
            return;
        }

        ChartRegionSales.setDataSource(cities);
        ChartRegionSales.dataBind();
        ToolbarTextChartScope.setText(ChartInteractionData.regionName(e.getDataKey()) + " · 城市销售额");
        btnBack.setEnabled(true);
    }

    public void btnBack_Click(Object sender, EventArgs e) {
        bindRegionTotals();
    }
}
