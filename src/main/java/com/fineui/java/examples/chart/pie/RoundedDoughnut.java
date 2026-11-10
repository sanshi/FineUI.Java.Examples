package com.fineui.java.examples.chart.pie;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/rounded-doughnut")
public class RoundedDoughnut extends PageBase {
    Chart ChartPieRoundedDoughnut;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartPieRoundedDoughnut.setDataSource(List.of(
                    Map.of("category", "Search Engine", "value", 1048),
                    Map.of("category", "Direct", "value", 735),
                    Map.of("category", "Email", "value", 580),
                    Map.of("category", "Union Ads", "value", 484),
                    Map.of("category", "Video Ads", "value", 300)
            ));
            ChartPieRoundedDoughnut.dataBind();
        }
    }
}
