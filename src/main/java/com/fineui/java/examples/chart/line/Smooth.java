package com.fineui.java.examples.chart.line;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/smooth")
public class Smooth extends PageBase {
    Chart ChartLineSmooth;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartLineSmooth.setDataSource(List.of(
                    Map.of("category", "Mon", "value", 820),
                    Map.of("category", "Tue", "value", 932),
                    Map.of("category", "Wed", "value", 901),
                    Map.of("category", "Thu", "value", 934),
                    Map.of("category", "Fri", "value", 1290),
                    Map.of("category", "Sat", "value", 1330),
                    Map.of("category", "Sun", "value", 1320)
            ));
            ChartLineSmooth.dataBind();
        }
    }
}
