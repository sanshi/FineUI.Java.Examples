package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/spacing")
public class Spacing extends PageBase {
    Chart ChartBarSpacing;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarSpacing.setDataSource(List.of(
                    Map.of("category", "A", "first", 23, "second", 12),
                    Map.of("category", "B", "first", 24, "second", 14),
                    Map.of("category", "C", "first", 18, "second", 9),
                    Map.of("category", "D", "first", 25, "second", 9),
                    Map.of("category", "E", "first", 18, "second", 11)
            ));
            ChartBarSpacing.dataBind();
        }
    }
}
