package com.fineui.java.examples.business;

import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Panel;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.business.BusinessData.Order;
import com.fineui.java.examples.code.PageBase;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

@FineUIPage("business/sales-analysis")
public class SalesAnalysis extends PageBase {
    private DropDownList Period;
    private DropDownList Month;
    private ToolbarText Total;
    private Panel TrendPanel;
    private Chart Trend;
    private Grid Products;
    private Grid Details;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindSales(null);
        }
    }

    public void Period_Changed(Object sender, EventArgs e) {
        bindSales(null);
    }

    public void Month_Changed(Object sender, EventArgs e) {
        bindSales(Month.getSelectedValue());
    }

    public void Trend_PointClick(Object sender, ChartPointEventArgs e) {
        bindSales(e.getPointID());
    }

    private void bindSales(String monthId) {
        // 保留当前时间范围中的所有柱，从同一批订单生成有效月份，按业务键联动两张表。
        String value = Period.getSelectedValue();
        int quarter = value != null && value.matches("[1-4]") ? Integer.parseInt(value) : 0;
        String period = quarter == 0 ? "全年" : "第" + "一二三四".charAt(quarter - 1) + "季度";
        var orders = BusinessData.orders(session()).stream()
                .filter(o -> quarter == 0 || o.quarter() == quarter).toList();
        var monthly = orders.stream().collect(Collectors.groupingBy(Order::month, TreeMap::new, Collectors.summingInt(Order::amount)));
        var months = monthly.entrySet().stream().map(e -> Map.<String, Object>of(
                "Id", String.format(Locale.ROOT, "2026-%02d", e.getKey()),
                "Category", e.getKey() + "月", "Amount", e.getValue())).toList();

        Trend.setDataSource(months);
        Trend.dataBind();
        var selected = months.stream().filter(m -> m.get("Id").equals(monthId)).findFirst().orElse(null);
        Month.setDataSource(months);
        Month.dataBind();
        Month.setSelectedValue(selected == null ? "" : monthId);
        TrendPanel.setTitle("月度销售额（元） · " + period);
        var rows = selected == null ? orders : orders.stream().filter(o -> o.date().startsWith(monthId)).toList();
        String scope = selected == null ? period : selected.get("Category").toString();
        int amount = rows.stream().mapToInt(Order::amount).sum();
        long customerCount = rows.stream().map(Order::customerId).distinct().count();
        int average = rows.isEmpty() ? 0 : (int) Math.round((double) amount / rows.size());
        Total.setText(customerCount + " 家客户　平均每单 " + BusinessData.money(average));

        Products.setTitle(scope + "产品销售额");
        var byProduct = rows.stream().collect(Collectors.groupingBy(Order::sku, TreeMap::new, Collectors.toList()));
        Products.setDataSource(byProduct.values().stream().map(group -> {
            Order first = group.get(0);
            int sales = group.stream().mapToInt(Order::amount).sum();
            return Map.<String, Object>of("Sku", first.sku(), "Product", first.productName(), "Count", group.size(),
                    "Amount", sales, "Share", amount == 0 ? 0 : Math.round(1000.0 * sales / amount) / 10.0);
        }).sorted(Comparator.comparingInt((Map<String, Object> p) -> (int) p.get("Amount")).reversed()).toList());
        Products.dataBind();
        BusinessData.bindOrderLines(Details, session(), rows, scope + "订单");
    }
}
