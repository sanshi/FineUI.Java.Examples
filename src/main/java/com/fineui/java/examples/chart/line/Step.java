package com.fineui.java.examples.chart.line;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/step")
public class Step extends PageBase {
    Chart ChartLineStep;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartLineStep.setDataSource(List.of(
                    Map.of("category", "Mon", "atStart", 120, "atMiddle", 220, "atEnd", 450),
                    Map.of("category", "Tue", "atStart", 132, "atMiddle", 282, "atEnd", 432),
                    Map.of("category", "Wed", "atStart", 101, "atMiddle", 201, "atEnd", 401),
                    Map.of("category", "Thu", "atStart", 134, "atMiddle", 234, "atEnd", 454),
                    Map.of("category", "Fri", "atStart", 90, "atMiddle", 290, "atEnd", 590),
                    Map.of("category", "Sat", "atStart", 230, "atMiddle", 430, "atEnd", 530),
                    Map.of("category", "Sun", "atStart", 210, "atMiddle", 410, "atEnd", 510)
            ));
            ChartLineStep.dataBind();
        }
    }
}
