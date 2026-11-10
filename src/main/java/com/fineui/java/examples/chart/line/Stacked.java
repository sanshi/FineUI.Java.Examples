package com.fineui.java.examples.chart.line;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/line/stacked")
public class Stacked extends PageBase {
    Chart ChartLineStacked;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartLineStacked.setDataSource(List.of(
                    Map.of(
                        "category", "Mon",
                        "email", 120, "unionAds", 220, "videoAds", 150,
                        "direct", 320, "searchEngine", 820
                    ),
                    Map.of(
                        "category", "Tue",
                        "email", 132, "unionAds", 182, "videoAds", 232,
                        "direct", 332, "searchEngine", 932
                    ),
                    Map.of(
                        "category", "Wed",
                        "email", 101, "unionAds", 191, "videoAds", 201,
                        "direct", 301, "searchEngine", 901
                    ),
                    Map.of(
                        "category", "Thu",
                        "email", 134, "unionAds", 234, "videoAds", 154,
                        "direct", 334, "searchEngine", 934
                    ),
                    Map.of(
                        "category", "Fri",
                        "email", 90, "unionAds", 290, "videoAds", 190,
                        "direct", 390, "searchEngine", 1290
                    ),
                    Map.of(
                        "category", "Sat",
                        "email", 230, "unionAds", 330, "videoAds", 330,
                        "direct", 330, "searchEngine", 1330
                    ),
                    Map.of(
                        "category", "Sun",
                        "email", 210, "unionAds", 310, "videoAds", 410,
                        "direct", 320, "searchEngine", 1320
                    )
            ));
            ChartLineStacked.dataBind();
        }
    }
}
