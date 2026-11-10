package com.fineui.java.examples.chart.line;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/basic")
public class Basic extends PageBase {
    Chart ChartLine;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartLine.setDataSource(List.of(
                    Map.of("category", "Mon", "value", 150),
                    Map.of("category", "Tue", "value", 230),
                    Map.of("category", "Wed", "value", 224),
                    Map.of("category", "Thu", "value", 218),
                    Map.of("category", "Fri", "value", 135),
                    Map.of("category", "Sat", "value", 147),
                    Map.of("category", "Sun", "value", 260)
            ));
            ChartLine.dataBind();
        }
    }
}
