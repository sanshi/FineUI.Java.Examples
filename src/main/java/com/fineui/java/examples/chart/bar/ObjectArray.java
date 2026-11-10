package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/object-array")
public class ObjectArray extends PageBase {
    Chart ChartBarObjectArray;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarObjectArray.setDataSource(List.of(
                    Map.of("category", "Matcha Latte", "year2015", 43.3, "year2016", 85.8, "year2017", 93.7),
                    Map.of("category", "Milk Tea", "year2015", 83.1, "year2016", 73.4, "year2017", 55.1),
                    Map.of("category", "Cheese Cocoa", "year2015", 86.4, "year2016", 65.2, "year2017", 82.5),
                    Map.of("category", "Walnut Brownie", "year2015", 72.4, "year2016", 53.9, "year2017", 39.1)
            ));
            ChartBarObjectArray.dataBind();
        }
    }
}
