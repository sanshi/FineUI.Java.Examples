package com.fineui.java.examples.chart.line;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/dashed")
public class Dashed extends PageBase {
    Chart ChartLineDashed;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartLineDashed.setDataSource(List.of(
                    Map.of("category", "A", "value", 10),
                    Map.of("category", "B", "value", 22),
                    Map.of("category", "C", "value", 28),
                    Map.of("category", "D", "value", 23),
                    Map.of("category", "E", "value", 19)
            ));
            ChartLineDashed.dataBind();
        }
    }
}
