package com.fineui.java.examples.chart.area;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.CheckBoxList;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.data.RegionSalesData;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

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
        var totals = RegionSalesData.regionTrend(regionKeys);
        ChartAreaSales.setDataSource(totals);
        ChartAreaSales.dataBind();
        ToolbarTextChartScope.setText(areaSummary(totals));
    }

    public void cblRegions_SelectedIndexChanged(Object sender, EventArgs e) {
        bindRegions(cblRegions.getSelectedValueArray());
    }

    private static String areaSummary(List<ChartRow> rows) {
        return rows.isEmpty() ? "请选择至少一个区域"
                : "所选区域销售额合计 " + rows.stream().mapToInt(ChartRow::getAmount).sum() + " 元";
    }
}
