package com.fineui.java.examples.chart.bar;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.examples.chart.data.RegionSalesData;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import java.util.Comparator;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;

@FineUIPage("chart/bar/sales-threshold")
public class SalesThreshold extends PageBase {
    Chart ChartSalesThreshold;
    ToolbarText ToolbarTextChartScope;
    NumberBox nbxMinimum;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            nbxMinimum.setValue("0");
            var rows = regionThreshold("0");
            ChartSalesThreshold.setDataSource(rows);
            ChartSalesThreshold.dataBind();
            ToolbarTextChartScope.setText(thresholdSummary(rows));
        }
    }

    public void btnFilter_Click(Object sender, EventArgs e) {
        String minimum = nbxMinimum.getValue();
        var rows = regionThreshold(minimum);
        if (rows != null) {
            ChartSalesThreshold.setDataSource(rows);
            ChartSalesThreshold.dataBind();
        }
        ToolbarTextChartScope.setText(thresholdSummary(rows));
    }

    private static List<ChartRow> regionThreshold(String minimum) {
        if (minimum == null || !minimum.matches("[0-9]+")) {
            return null;
        }

        try {
            int value = Integer.parseInt(minimum);
            return RegionSalesData.regionTotals().stream().filter(row -> row.getAmount() >= value)
                    .sorted(Comparator.comparingInt(ChartRow::getAmount).reversed()).toList();
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static String thresholdSummary(List<ChartRow> rows) {
        if (rows == null) {
            return "请输入非负整数金额";
        }
        return rows.isEmpty() ? "没有达到门槛的区域" : "符合门槛的区域：" + rows.size() + " 个";
    }
}
