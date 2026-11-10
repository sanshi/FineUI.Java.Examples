package com.fineui.java.examples.chart.pie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("chart/pie/scrollable-legend")
public class ScrollableLegend extends PageBase {
    Chart ChartPieScrollableLegend;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            ChartPieScrollableLegend.setDataSource(getRows());
            ChartPieScrollableLegend.dataBind();
        }
    }

    private static List<Map<String, Object>> getRows() {
        String surnames = "赵钱孙李周吴郑王冯陈褚卫蒋沈韩杨朱秦尤许何吕施张孔曹严华金魏陶姜戚谢邹喻柏水窦章云苏潘葛奚范彭郎鲁韦昌马苗凤花方俞任袁柳酆鲍史唐费廉岑薛雷贺倪汤滕殷罗毕郝邬安常乐于时傅皮卞齐康伍余元卜顾孟平黄和穆萧尹姚邵湛汪祁毛禹狄米贝明臧计伏成戴谈宋茅庞熊纪舒屈项祝董梁杜阮蓝闵席季麻强贾路娄危";
        var random = ThreadLocalRandom.current();
        var rows = new ArrayList<Map<String, Object>>();
        for (int index = 0; index < 50; index++) {
            // 沿用官网两种姓名格式，例如「赵王吴」或「赵钱孙李·周吴」。
            String name = random.nextDouble() > 0.65
                    ? makeNamePart(random, surnames, 4, 1) + "·" + makeNamePart(random, surnames, 3, 0)
                    : makeNamePart(random, surnames, 2, 1);
            rows.add(Map.of("category", name, "value", Math.round(random.nextDouble() * 100000)));
        }
        return rows;
    }

    private static String makeNamePart(ThreadLocalRandom random, String surnames, int lengthRange, int minimumLength) {
        int length = (int) Math.ceil(random.nextDouble() * lengthRange + minimumLength);
        var part = new StringBuilder(length);
        for (int index = 0; index < length; index++) {
            part.append(surnames.charAt(random.nextInt(surnames.length())));
        }
        return part.toString();
    }
}
