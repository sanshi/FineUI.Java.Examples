package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/point-color")
public class PointColor extends PageBase {
    Chart ChartBarPointColor;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarPointColor.setDataSource(List.of(
                    Map.of("category", "Mon", "value", 120, "pointColor", ""),
                    Map.of("category", "Tue", "value", 200, "pointColor", "#505372"),
                    Map.of("category", "Wed", "value", 150, "pointColor", ""),
                    Map.of("category", "Thu", "value", 80, "pointColor", ""),
                    Map.of("category", "Fri", "value", 70, "pointColor", ""),
                    Map.of("category", "Sat", "value", 110, "pointColor", ""),
                    Map.of("category", "Sun", "value", 130, "pointColor", "")
            ));
            ChartBarPointColor.dataBind();
        }
    }
}
