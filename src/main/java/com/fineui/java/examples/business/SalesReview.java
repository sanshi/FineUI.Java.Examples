package com.fineui.java.examples.business;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.HiddenField;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.business.BusinessData.Order;
import com.fineui.java.examples.code.PageBase;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@FineUIPage("business/sales-review")
public class SalesReview extends PageBase {
    private ToolbarText Annual;
    private HiddenField Snapshot;
    private Grid Review;
    private Grid Details;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindReview(BusinessData.orders(session()), "全部订单");
        }
    }

    private void bindReview(List<Order> orders, String caption) {
        Snapshot.setText(String.valueOf(orders.stream().mapToInt(Order::revision).sum()));
        Annual.setText("2026 年　" + orders.size() + " 笔　合计 "
                + BusinessData.money(orders.stream().mapToInt(Order::amount).sum()));
        var products = orders.stream().collect(Collectors.groupingBy(Order::sku, LinkedHashMap::new, Collectors.toList()));
        Review.setDataSource(products.values().stream().map(group -> {
            int[] quarters = new int[4];
            for (Order order : group) {
                quarters[order.quarter() - 1] += order.amount();
            }
            Order first = group.get(0);
            return Map.of("Sku", first.sku(), "Product", first.product(),
                    "Q1", quarters[0], "Q2", quarters[1], "Q3", quarters[2], "Q4", quarters[3]);
        }).toList());
        Review.dataBind();
        BusinessData.bindOrderLines(Details, session(), orders, caption);
    }

    private record Cell(String sku, int quarter) {
    }

    public void Inspect_Click(Object sender, EventArgs e) {
        // 另一窗口保存订单后，旧选区已经不能代表屏幕上的金额。
        var orders = BusinessData.orders(session());
        if (!String.valueOf(orders.stream().mapToInt(Order::revision).sum()).equals(Snapshot.getText())) {
            Review.setSelectedCell(new String[0]);
            bindReview(orders, "订单已更新，请重新选择");
            return;
        }

        // 逐块配对产品与季度，避免把两块选区之间未选的订单算进来。
        var selected = new HashSet<Cell>();
        for (var range : Review.getSelectedCellRanges()) {
            for (String sku : range.getRowIds()) {
                for (String column : range.getColumnIds()) {
                    if (column.matches("Q[1-4]")) {
                        selected.add(new Cell(sku, column.charAt(1) - '0'));
                    }
                }
            }
        }
        var rows = orders.stream()
                .filter(o -> selected.contains(new Cell(o.sku(), o.quarter()))).toList();
        String caption = selected.isEmpty() ? "请先框选季度金额" : "选区明细 · " + selected.size() + " 个金额";
        BusinessData.bindOrderLines(Details, session(), rows, caption);
    }

    public void ResetReview_Click(Object sender, EventArgs e) {
        Review.setSelectedCell(new String[0]);
        bindReview(BusinessData.orders(session()), "全部订单");
    }
}
