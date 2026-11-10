package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/negative")
public class Negative extends PageBase {
    Chart ChartBarNegative;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarNegative.setDataSource(List.of(
                    Map.of("category", "Mon", "profit", 200, "income", 320, "expenses", -120),
                    Map.of("category", "Tue", "profit", 170, "income", 302, "expenses", -132),
                    Map.of("category", "Wed", "profit", 240, "income", 341, "expenses", -101),
                    Map.of("category", "Thu", "profit", 244, "income", 374, "expenses", -134),
                    Map.of("category", "Fri", "profit", 200, "income", 390, "expenses", -190),
                    Map.of("category", "Sat", "profit", 220, "income", 450, "expenses", -230),
                    Map.of("category", "Sun", "profit", 210, "income", 420, "expenses", -210)
            ));
            ChartBarNegative.dataBind();
        }
    }
}
