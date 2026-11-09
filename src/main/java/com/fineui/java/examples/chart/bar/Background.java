package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/background")
public class Background extends PageBase {
    Chart ChartBarBackground;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarBackground.setDataSource(List.of(
                    Map.of("category", "Mon", "value", 120),
                    Map.of("category", "Tue", "value", 200),
                    Map.of("category", "Wed", "value", 150),
                    Map.of("category", "Thu", "value", 80),
                    Map.of("category", "Fri", "value", 70),
                    Map.of("category", "Sat", "value", 110),
                    Map.of("category", "Sun", "value", 130)
            ));
            ChartBarBackground.dataBind();
        }
    }
}
