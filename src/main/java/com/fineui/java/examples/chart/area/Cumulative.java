package com.fineui.java.examples.chart.area;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.CheckBox;
import com.fineui.java.examples.chart.data.RegionSalesData;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import java.util.ArrayList;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

@FineUIPage("chart/area/cumulative")
public class Cumulative extends PageBase {
    Chart ChartCumulativeSales;
    ToolbarText ToolbarTextChartScope;
    CheckBox cbxCumulative;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            var rows = areaAmounts(false);
            ChartCumulativeSales.setDataSource(rows);
            ChartCumulativeSales.dataBind();
            ToolbarTextChartScope.setText(areaModeSummary(false));
        }
    }

    public void cbxCumulative_CheckedChanged(Object sender, EventArgs e) {
        boolean cumulative = cbxCumulative.isChecked();
        var rows = areaAmounts(cumulative);
        ChartCumulativeSales.setDataSource(rows);
        ChartCumulativeSales.dataBind();
        ToolbarTextChartScope.setText(areaModeSummary(cumulative));
    }

    private static List<ChartRow> areaAmounts(boolean cumulative) {
        var rows = RegionSalesData.regionTrend();
        if (!cumulative) {
            return rows;
        }

        // 截至当月包含之前各月。比如 5 月的累计值是 4 月和 5 月的销售额之和。
        int total = 0;
        var result = new ArrayList<ChartRow>();
        for (ChartRow row : rows) {
            total += row.getAmount();
            result.add(new ChartRow(row.getKey(), row.getCategory(), total));
        }
        return result;
    }

    private static String areaModeSummary(boolean cumulative) {
        return cumulative ? "统计口径：截至当月累计" : "统计口径：本月金额";
    }
}
