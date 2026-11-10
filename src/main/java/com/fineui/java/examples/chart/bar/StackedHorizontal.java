package com.fineui.java.examples.chart.bar;

import java.util.List;
import java.util.Map;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/bar/stacked-horizontal")
public class StackedHorizontal extends PageBase {
    Chart ChartBarStackedHorizontal;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartBarStackedHorizontal.setDataSource(List.of(
                    Map.of(
                        "category", "Mon",
                        "direct", 320, "mailAd", 120, "affiliateAd", 220,
                        "videoAd", 150, "searchEngine", 820
                    ),
                    Map.of(
                        "category", "Tue",
                        "direct", 302, "mailAd", 132, "affiliateAd", 182,
                        "videoAd", 212, "searchEngine", 832
                    ),
                    Map.of(
                        "category", "Wed",
                        "direct", 301, "mailAd", 101, "affiliateAd", 191,
                        "videoAd", 201, "searchEngine", 901
                    ),
                    Map.of(
                        "category", "Thu",
                        "direct", 334, "mailAd", 134, "affiliateAd", 234,
                        "videoAd", 154, "searchEngine", 934
                    ),
                    Map.of(
                        "category", "Fri",
                        "direct", 390, "mailAd", 90, "affiliateAd", 290,
                        "videoAd", 190, "searchEngine", 1290
                    ),
                    Map.of(
                        "category", "Sat",
                        "direct", 330, "mailAd", 230, "affiliateAd", 330,
                        "videoAd", 330, "searchEngine", 1330
                    ),
                    Map.of(
                        "category", "Sun",
                        "direct", 320, "mailAd", 210, "affiliateAd", 310,
                        "videoAd", 410, "searchEngine", 1320
                    )
            ));
            ChartBarStackedHorizontal.dataBind();
        }
    }
}
