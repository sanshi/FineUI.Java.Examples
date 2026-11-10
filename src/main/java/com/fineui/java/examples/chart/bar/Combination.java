package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/combination")
public class Combination extends PageBase {
    Chart ChartCombo;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartCombo.setDataSource(List.of(
                    Map.of("category", "Jan", "evaporation", 2.0, "precipitation", 2.6, "temperature", 2.0),
                    Map.of("category", "Feb", "evaporation", 4.9, "precipitation", 5.9, "temperature", 2.2),
                    Map.of("category", "Mar", "evaporation", 7.0, "precipitation", 9.0, "temperature", 3.3),
                    Map.of("category", "Apr", "evaporation", 23.2, "precipitation", 26.4, "temperature", 4.5),
                    Map.of("category", "May", "evaporation", 25.6, "precipitation", 28.7, "temperature", 6.3),
                    Map.of("category", "Jun", "evaporation", 76.7, "precipitation", 70.7, "temperature", 10.2),
                    Map.of("category", "Jul", "evaporation", 135.6, "precipitation", 175.6, "temperature", 20.3),
                    Map.of("category", "Aug", "evaporation", 162.2, "precipitation", 182.2, "temperature", 23.4),
                    Map.of("category", "Sep", "evaporation", 32.6, "precipitation", 48.7, "temperature", 23.0),
                    Map.of("category", "Oct", "evaporation", 20.0, "precipitation", 18.8, "temperature", 16.5),
                    Map.of("category", "Nov", "evaporation", 6.4, "precipitation", 6.0, "temperature", 12.0),
                    Map.of("category", "Dec", "evaporation", 3.3, "precipitation", 2.3, "temperature", 6.2)
            ));
            ChartCombo.dataBind();
        }
    }
}
