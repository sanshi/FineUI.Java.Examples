package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/mix-line-bar")
public class MixLineBar extends PageBase {
    Chart ChartBarMixLineBar;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarMixLineBar.setDataSource(List.of(
                    Map.of("category", "Mon", "evaporation", 2.0, "precipitation", 2.6, "temperature", 2.0),
                    Map.of("category", "Tue", "evaporation", 4.9, "precipitation", 5.9, "temperature", 2.2),
                    Map.of("category", "Wed", "evaporation", 7.0, "precipitation", 9.0, "temperature", 3.3),
                    Map.of("category", "Thu", "evaporation", 23.2, "precipitation", 26.4, "temperature", 4.5),
                    Map.of("category", "Fri", "evaporation", 25.6, "precipitation", 28.7, "temperature", 6.3),
                    Map.of("category", "Sat", "evaporation", 76.7, "precipitation", 70.7, "temperature", 10.2),
                    Map.of("category", "Sun", "evaporation", 135.6, "precipitation", 175.6, "temperature", 20.3)
            ));
            ChartBarMixLineBar.dataBind();
        }
    }
}
