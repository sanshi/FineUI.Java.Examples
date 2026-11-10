package com.fineui.java.examples.chart.area;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/area/stack-all")
public class StackAll extends PageBase {
    Chart ChartAreaStackAll;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartAreaStackAll.setDataSource(List.of(
                    Map.of("category", "1", "baseline", 3, "change", 1),
                    Map.of("category", "2", "baseline", 1, "change", 1),
                    Map.of("category", "3", "baseline", 2, "change", 1),
                    Map.of("category", "4", "baseline", -1, "change", 1),
                    Map.of("category", "5", "baseline", -3, "change", 1),
                    Map.of("category", "6", "baseline", 1, "change", 1),
                    Map.of("category", "7", "baseline", 3, "change", 1),
                    Map.of("category", "8", "baseline", -3, "change", -1),
                    Map.of("category", "9", "baseline", -1, "change", -1),
                    Map.of("category", "10", "baseline", -2, "change", -1),
                    Map.of("category", "11", "baseline", 1, "change", -1),
                    Map.of("category", "12", "baseline", 3, "change", -1),
                    Map.of("category", "13", "baseline", -1, "change", -1),
                    Map.of("category", "14", "baseline", -3, "change", -1)
            ));
            ChartAreaStackAll.dataBind();
        }
    }
}
