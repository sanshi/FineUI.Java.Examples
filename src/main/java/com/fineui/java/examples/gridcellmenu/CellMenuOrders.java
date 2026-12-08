package com.fineui.java.examples.gridcellmenu;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** 订单号保留前导零，不同的仓库和备注可用于核对剪切来源和粘贴目标。 */
public final class CellMenuOrders {
    private CellMenuOrders() {
    }

    public static List<Map<String, Object>> rows() {
        return List.of(
                order("105", "00105", 2, "上海仓", "分批发货", "发运中", "上海小满商贸", "直营网店", "上海市浦东新区", "2026-12-04"),
                order("118", "00118", 3, "苏州仓", "等待复核", "待复核", "苏州恒达文具", "企业直采", "苏州市工业园区", "2026-12-05"),
                order("109", "00109", 1, "杭州仓", "自提", "待自提", "杭州一川书店", "门店订单", "杭州市拱墅区", "2026-12-05"),
                order("204", "00204", 4, "南京仓", "待发运", "待出库", "南京金陵办公", "企业直采", "南京市鼓楼区", "2026-12-06"),
                order("205", "00205", 5, "上海仓", "送货前电话联系", "待出库", "上海木棉书店", "门店订单", "上海市徐汇区", "2026-12-06"),
                order("206", "00206", 6, "苏州仓", "工作日收货", "待出库", "苏州青禾文具", "直营网店", "苏州市吴中区", "2026-12-07"),
                order("207", "00207", 7, "杭州仓", "分两箱装", "拣货中", "杭州方圆文具", "直营网店", "杭州市西湖区", "2026-12-07"),
                order("208", "00208", 8, "南京仓", "下午收货", "待出库", "南京新知书店", "企业直采", "南京市建邺区", "2026-12-08"));
    }

    /** 扩展为 24 笔待发运订单，让行号拖选可以越过当前可见范围。 */
    public static List<Map<String, Object>> dispatchRows() {
        var orders = new ArrayList<>(rows());
        for (int position = 9; position <= 24; position++) {
            String id = Integer.toString(200 + position);
            orders.add(order(id, "00" + id, position, "南京仓", "待发运", "待出库",
                    "南京金陵办公", "企业直采", "南京市鼓楼区", "2026-12-08"));
        }
        return orders;
    }

    private static Map<String, Object> order(String id, String code, int quantity, String warehouse,
                                             String remark, String status, String customer, String channel,
                                             String destination, String shipDate) {
        return Map.of("Id", id, "Code", code, "Quantity", quantity, "Warehouse", warehouse,
                "Remark", remark, "Status", status, "Customer", customer, "Channel", channel,
                "Destination", destination, "ShipDate", shipDate);
    }
}
