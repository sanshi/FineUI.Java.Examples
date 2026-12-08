package com.fineui.java.examples.code;

import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.GroupField;
import com.fineui.java.core.controls.RenderField;
import com.fineui.java.core.enums.TextAlign;

/** 月度报表的分组与叶子列使用稳定标识，重新排列后仍能找到同一字段。 */
public final class MonthlyReportColumns {
    private MonthlyReportColumns() { }

    // 分组内部使用混合列宽，覆盖跨列分配时的累积舍入。
    private static final int[] LEAF_WIDTHS = {70, 100, 110, 150};

    // 叶子列表头文本：发货用全部 18 个，开票用前 17 个
    private static final String[] SUB_LEAF_NAMES = {
            "金额", "数量", "单价", "去年同期", "去年变化率", "环比", "本年累计", "累计占比", "完成率",
            "目标", "差额", "预测", "实际", "偏差", "均价", "折扣", "税额", "备注"};

    // 生成全部列：5 个锁定列 + 12 个月 ×（发货 18 列 + 开票 17 列），共 425 个叶子列
    public static void addColumns(Grid grid) {
        addLockedColumn(grid, "客户编号", "khbh", 90);
        addLockedColumn(grid, "客户名称", "khmc", 150);
        addLockedColumn(grid, "产品", "product", 100);
        addLockedColumn(grid, "期初", "qc", 90);
        addLockedColumn(grid, "期末", "qm", 90);

        // 12 个月，每月一个分组，月下再分「发货 / 开票」两个子分组
        for (int month = 1; month <= 12; month++) {
            GroupField monthGroup = new GroupField();
            monthGroup.setColumnId("m" + month);
            monthGroup.setHeaderText(month + "月");
            monthGroup.setTextAlign(TextAlign.Center);

            GroupField fhGroup = new GroupField();
            fhGroup.setColumnId("m" + month + "_fh");
            fhGroup.setHeaderText("发货");
            fhGroup.setTextAlign(TextAlign.Center);
            for (int i = 0; i < 18; i++) {
                fhGroup.addColumn(leafColumn(SUB_LEAF_NAMES[i], "m" + month + "_fh_" + i, i));
            }
            monthGroup.addColumn(fhGroup);

            GroupField kpGroup = new GroupField();
            kpGroup.setColumnId("m" + month + "_kp");
            kpGroup.setHeaderText("开票");
            kpGroup.setTextAlign(TextAlign.Center);
            for (int i = 0; i < 17; i++) {
                kpGroup.addColumn(leafColumn(SUB_LEAF_NAMES[i], "m" + month + "_kp_" + i, i));
            }
            monthGroup.addColumn(kpGroup);

            grid.addColumn(monthGroup);
        }
    }

    // 左侧锁定列
    private static void addLockedColumn(Grid grid, String headerText, String field, int width) {
        RenderField column = new RenderField();
        column.setHeaderText(headerText);
        column.setColumnId(field);
        column.setDataField(field);
        column.setWidth(width);
        column.setLocked(true);
        grid.addColumn(column);
    }

    // 月分组下的叶子列：混合列宽、右对齐
    private static RenderField leafColumn(String headerText, String field, int leafIndex) {
        RenderField column = new RenderField();
        column.setHeaderText(headerText);
        column.setColumnId(field);
        column.setDataField(field);
        column.setWidth(LEAF_WIDTHS[leafIndex % LEAF_WIDTHS.length]);
        column.setTextAlign(TextAlign.Right);
        return column;
    }
}
