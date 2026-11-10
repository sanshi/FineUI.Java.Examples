package com.fineui.java.examples.chart.pie;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/rose")
public class Rose extends PageBase {
    Chart ChartPieRose;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartPieRose.setDataSource(List.of(
                    Map.of("category", "A", "value", 100),
                    Map.of("category", "B", "value", 200),
                    Map.of("category", "C", "value", 300),
                    Map.of("category", "D", "value", 400),
                    Map.of("category", "E", "value", 500)
            ));
            ChartPieRose.dataBind();
        }
    }
}
