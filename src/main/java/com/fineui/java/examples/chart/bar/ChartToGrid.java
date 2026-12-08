package com.fineui.java.examples.chart.bar;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Chart;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.core.ChartPointEventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.ToolbarText;

@FineUIPage("chart/bar/chart-to-grid")
public class ChartToGrid extends PageBase {
    Chart ChartSales;
    Grid GridOrders;
    ToolbarText ToolbarTextOrderScope;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindSales(false);
            bindOrders(null, false);
        }
    }

    private void bindSales(boolean recent) {
        ChartSales.setDataSource(SalesOrderData.months(recent));
        ChartSales.dataBind();
    }

    private void bindOrders(String month, boolean recent) {
        var orders = SalesOrderData.orders(month, recent);
        GridOrders.setDataSource(orders);
        GridOrders.dataBind();
        ToolbarTextOrderScope.setText(SalesOrderData.orderScope(month, recent, orders.size()));
    }

    public void ChartSales_PointClick(Object sender, ChartPointEventArgs e) {
        if (SalesOrderData.hasMonth(e.getPointID())) {
            bindOrders(e.getPointID(), false);
        }
    }

    public void btnRecent_Click(Object sender, EventArgs e) {
        bindSales(true);
        bindOrders(null, true);
    }

    public void btnReset_Click(Object sender, EventArgs e) {
        bindSales(false);
        bindOrders(null, false);
    }
}
