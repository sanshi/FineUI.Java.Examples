package com.fineui.java.examples.chart.area;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/area/fill-color")
public class FillColor extends PageBase {
    Chart ChartAreaFillColor;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartAreaFillColor.setDataSource(List.of(
                    Map.of("category", "A", "first", 10, "second", 25),
                    Map.of("category", "B", "first", 22, "second", 14),
                    Map.of("category", "C", "first", 28, "second", 23),
                    Map.of("category", "D", "first", 23, "second", 35),
                    Map.of("category", "E", "first", 19, "second", 10)
            ));
            ChartAreaFillColor.dataBind();
        }
    }
}
