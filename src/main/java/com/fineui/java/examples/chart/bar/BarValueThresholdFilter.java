package com.fineui.java.examples.chart.bar;

import java.util.List;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.chart.data.ChartDataRows.ChartRow;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/bar-value-threshold-filter")
public class BarValueThresholdFilter extends PageBase {
    // 这页单独使用一组差距较大的金额。比如选择 4,500 元时，西北的 3,500 元柱会被筛掉。
    private static final List<ChartRow> THRESHOLD_SALES = List.of(
            new ChartRow("east", "华东", 68000),
            new ChartRow("south", "华南", 49000),
            new ChartRow("north", "华北", 32000),
            new ChartRow("southwest", "西南", 19000),
            new ChartRow("central", "华中", 9500),
            new ChartRow("northwest", "西北", 3500)
    );

    Chart ChartSalesThreshold;
    ToolbarText ToolbarTextChartScope;
    DropDownList ddlMinimum;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindSales("0");
        }
    }

    public void ddlMinimum_SelectedIndexChanged(Object sender, EventArgs e) {
        bindSales(ddlMinimum.getSelectedValue());
    }

    private void bindSales(String minimum) {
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
            return THRESHOLD_SALES.stream().filter(row -> row.getAmount() >= value).toList();
        } catch (NumberFormatException ignored) {
            return null;
        }
    }

    private static String thresholdSummary(List<ChartRow> rows) {
        if (rows == null) {
            return "请选择有效的最低销售额";
        }
        return rows.isEmpty() ? "没有达到门槛的区域" : "符合门槛的区域：" + rows.size() + " 个";
    }
}
