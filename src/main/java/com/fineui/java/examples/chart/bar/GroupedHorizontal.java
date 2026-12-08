package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/grouped-horizontal")
public class GroupedHorizontal extends PageBase {
    Chart ChartBarWorldPopulation;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarWorldPopulation.setDataSource(List.of(
                    Map.of("category", "Brazil", "population2011", 18203, "population2012", 19325),
                    Map.of("category", "Indonesia", "population2011", 23489, "population2012", 23438),
                    Map.of("category", "USA", "population2011", 29034, "population2012", 31000),
                    Map.of("category", "India", "population2011", 104970, "population2012", 121594),
                    Map.of("category", "China", "population2011", 131744, "population2012", 134141),
                    Map.of("category", "World", "population2011", 630230, "population2012", 681807)
            ));
            ChartBarWorldPopulation.dataBind();
        }
    }
}
