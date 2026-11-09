package com.fineui.java.examples.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;

/** Block 响应式仪表盘。 */
@FineUIPage("block/dashboard")
public class Dashboard extends PageBase {
    private static final List<String> CHART_COLORS = List.of(
            "#c23531", "#2f4554", "#61a0a8", "#d48265", "#91c7ae", "#749f83",
            "#ca8622", "#bda29a", "#6e7074", "#546570", "#c4ccd3");

    Grid Grid1;
    Chart ChartCardViews;
    Chart ChartCardTrend;
    Chart ChartCardUsers;
    Chart ChartTabViews;
    Chart ChartTabUsers;
    Chart ChartTrafficSources;

    public void Page_Init(Object sender, EventArgs e) {
        getPageManager().watermark(true).watermarkText("I❤︎FineUI");
    }

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();

            // 卡片和页签共用同一份每日统计，切换页签时浏览量和用户数口径一致。
            List<Map<String, Object>> dailyChartRows = List.of(
                Map.of("category", "02/01", "views", 800, "users", 400),
                Map.of("category", "02/02", "views", 1000, "users", 500),
                Map.of("category", "02/03", "views", 600, "users", 300),
                Map.of("category", "02/04", "views", 1200, "users", 900),
                Map.of("category", "02/05", "views", 600, "users", 300),
                Map.of("category", "02/06", "views", 500, "users", 600),
                Map.of("category", "02/07", "views", 800, "users", 600),
                Map.of("category", "02/08", "views", 500, "users", 300),
                Map.of("category", "02/09", "views", 1500, "users", 800),
                Map.of("category", "02/10", "views", 1000, "users", 1200),
                Map.of("category", "02/11", "views", 900, "users", 200),
                Map.of("category", "02/12", "views", 600, "users", 300)
            );
            List<Chart> dailyCharts = List.of(ChartCardViews, ChartCardTrend, ChartCardUsers, ChartTabViews, ChartTabUsers);
            for (Chart chart : dailyCharts) {
                chart.setPalette(createChartPalette());
                chart.setDataSource(dailyChartRows);
                chart.dataBind();
            }

            ChartTrafficSources.setPalette(createChartPalette());
            ChartTrafficSources.setDataSource(List.of(
                Map.of("category", "直接访问", "value", 335),
                Map.of("category", "邮件营销", "value", 310),
                Map.of("category", "联盟广告", "value", 234),
                Map.of("category", "视频广告", "value", 135),
                Map.of("category", "搜索引擎", "value", 1548)
            ));
            ChartTrafficSources.dataBind();
        }
    }

    private static String createChartPalette() {
        // 从旧版配色中随机选起点，保留颜色的相邻顺序。例如抽中 #61a0a8，就从它开始依次取色。
        int start = ThreadLocalRandom.current().nextInt(CHART_COLORS.size());
        List<String> colors = new ArrayList<>(CHART_COLORS.size());
        colors.addAll(CHART_COLORS.subList(start, CHART_COLORS.size()));
        colors.addAll(CHART_COLORS.subList(0, start));
        return String.join(",", colors);
    }
}
