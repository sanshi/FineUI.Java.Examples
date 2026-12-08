package com.fineui.java.examples.gridclipboard;

import java.util.List;
import java.util.Map;

/** 前两天是轮班样本，周三至周六保留待安排状态，可在拖动后逐行核对结果。 */
public final class FillScheduleData {
    private FillScheduleData() {
    }

    public static List<Map<String, Object>> rows() {
        return List.of(
                row("101", "周一", "早班", 10, "客服一组", "在线咨询"),
                row("102", "周二", "晚班", 20, "客服一组", "在线咨询"),
                row("103", "周三", "待安排", 0, "客服一组", "在线咨询"),
                row("104", "周四", "待安排", 0, "客服一组", "在线咨询"),
                row("105", "周五", "待安排", 0, "客服一组", "在线咨询"),
                row("106", "周六", "待安排", 0, "客服一组", "在线咨询"),
                row("107", "周日", "早班", 12, "客服二组", "售后热线"),
                row("108", "下周一", "晚班", 18, "客服二组", "售后热线"));
    }

    private static Map<String, Object> row(String id, String day, String shift, int quantity, String team, String channel) {
        return Map.of("Id", id, "Day", day, "Shift", shift, "Quantity", quantity, "Team", team, "Channel", channel);
    }
}
