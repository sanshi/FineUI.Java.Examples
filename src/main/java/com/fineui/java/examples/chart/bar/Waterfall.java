package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/waterfall")
public class Waterfall extends PageBase {
    Chart ChartBarWaterfall;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarWaterfall.setDataSource(List.of(
                    Map.of("category", "Total", "offset", 0, "cost", 2900),
                    Map.of("category", "Rent", "offset", 1700, "cost", 1200),
                    Map.of("category", "Utilities", "offset", 1400, "cost", 300),
                    Map.of("category", "Transportation", "offset", 1200, "cost", 200),
                    Map.of("category", "Meals", "offset", 300, "cost", 900),
                    Map.of("category", "Other", "offset", 0, "cost", 300)
            ));
            ChartBarWaterfall.dataBind();
        }
    }
}
