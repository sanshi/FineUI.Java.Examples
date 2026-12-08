package com.fineui.java.examples.gridclipboard;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** 每次新建八笔待分配订单，让首次粘贴和刷新未保存修改时都有相同的起始数据。 */
public final class CellPasteOrders {
    private CellPasteOrders() {
    }

    public static List<Map<String, Object>> rows() {
        List<Map<String, Object>> orders = new ArrayList<>();
        for (int index = 1; index <= 8; index++) {
            orders.add(Map.of("Id", String.valueOf(100 + index), "Code", "待分配-" + index,
                    "Quantity", 1, "Amount", 0, "Remark", "待确认", "Channel", index <= 4 ? "直营网店" : "企业直采"));
        }
        return orders;
    }
}
