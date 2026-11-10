package com.fineui.java.examples.chart.area;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/area/gradient-stacked")
public class GradientStacked extends PageBase {
    Chart ChartAreaGradientStacked;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartAreaGradientStacked.setDataSource(List.of(
                    Map.of(
                        "category", "Mon",
                        "line1", 140, "line2", 120, "line3", 320,
                        "line4", 220, "line5", 220
                    ),
                    Map.of(
                        "category", "Tue",
                        "line1", 232, "line2", 282, "line3", 132,
                        "line4", 402, "line5", 302
                    ),
                    Map.of(
                        "category", "Wed",
                        "line1", 101, "line2", 111, "line3", 201,
                        "line4", 231, "line5", 181
                    ),
                    Map.of(
                        "category", "Thu",
                        "line1", 264, "line2", 234, "line3", 334,
                        "line4", 134, "line5", 234
                    ),
                    Map.of(
                        "category", "Fri",
                        "line1", 90, "line2", 220, "line3", 190,
                        "line4", 190, "line5", 210
                    ),
                    Map.of(
                        "category", "Sat",
                        "line1", 340, "line2", 340, "line3", 130,
                        "line4", 230, "line5", 290
                    ),
                    Map.of(
                        "category", "Sun",
                        "line1", 250, "line2", 310, "line3", 220,
                        "line4", 120, "line5", 150
                    )
            ));
            ChartAreaGradientStacked.dataBind();
        }
    }
}
