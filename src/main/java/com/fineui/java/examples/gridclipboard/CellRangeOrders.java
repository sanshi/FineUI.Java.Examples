package com.fineui.java.examples.gridclipboard;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 订单按处理顺序排列，第一行和第三行之间还有一条 118 号订单。 */
public final class CellRangeOrders {
    private CellRangeOrders() {
    }

    public static List<Map<String, Object>> rows() {
        return List.of(
                order("105", "00105", 2, "1234.50", "分批发货", "上海仓"),
                order("118", "00118", 3, "0.00", "", "苏州仓"),
                order("109", "00109", 1, "240.00", "自提", "杭州仓"),
                order("151", "00151", 6, "390.00", "优先发货", "南京仓"),
                order("153", "00153", 4, "268.50", "工作日收货", "杭州仓"),
                order("157", "00157", 8, "640.00", "送货前电话联系", "上海仓"),
                order("163", "00163", 2, "98.00", "合并发货", "苏州仓"),
                order("168", "00168", 5, "560.00", "分两箱装", "南京仓"));
    }

    /** 十笔订单用于核对整列选择和金额排序，零金额的订单显示为待报价。 */
    public static List<Map<String, Object>> headerRows() {
        var orders = new ArrayList<>(rows());
        orders.add(order("172", "00172", 3, "216.00", "签收后回电", "苏州仓"));
        orders.add(order("175", "00175", 7, "980.00", "整箱发运", "上海仓"));

        return orders.stream().map(row -> {
            Map<String, Object> result = new LinkedHashMap<>(row);
            var amount = (BigDecimal) row.get("Amount");
            result.put("Status", amount.signum() == 0 ? "待报价" : "已报价");
            return result;
        }).toList();
    }

    /** 待报价的订单没有数量和金额，框选这一行时保留格数，空值不参与平均值计算。 */
    public static List<Map<String, Object>> statisticsRows() {
        var orders = new ArrayList<>(rows());
        orders.add(3, Map.of("Id", "142", "Code", "00142", "Remark", "待报价", "Warehouse", "杭州仓"));
        return orders;
    }

    private static Map<String, Object> order(String id, String code, int quantity, String amount, String remark, String warehouse) {
        return Map.of("Id", id, "Code", code, "Quantity", quantity,
                "Amount", new BigDecimal(amount), "Remark", remark, "Warehouse", warehouse);
    }
}
