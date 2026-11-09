package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/tick-align")
public class TickAlign extends PageBase {
    Chart ChartBarTickAlign;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarTickAlign.setDataSource(List.of(
                    Map.of("category", "Mon", "value", 10),
                    Map.of("category", "Tue", "value", 52),
                    Map.of("category", "Wed", "value", 200),
                    Map.of("category", "Thu", "value", 334),
                    Map.of("category", "Fri", "value", 390),
                    Map.of("category", "Sat", "value", 330),
                    Map.of("category", "Sun", "value", 220)
            ));
            ChartBarTickAlign.dataBind();
        }
    }
}
