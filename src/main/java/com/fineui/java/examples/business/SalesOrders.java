package com.fineui.java.examples.business;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridRowEventArgs;
import com.fineui.java.core.GridSortEventArgs;
import com.fineui.java.core.controls.Button;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.HiddenField;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.core.controls.SimpleForm;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.core.controls.TriggerBox;
import com.fineui.java.examples.business.BusinessData.Customer;
import com.fineui.java.examples.business.BusinessData.Order;
import com.fineui.java.examples.code.PageBase;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@FineUIPage("business/sales-orders")
public class SalesOrders extends PageBase {
    private HiddenField hfAppliedKeyword;
    private TriggerBox Keyword;
    private DropDownList FilterStatus;
    private DropDownList FilterOwner;
    private Grid Orders;
    private SimpleForm Details;
    private HiddenField OrderKey;
    private HiddenField OrderVersion;
    private HiddenField PriceValue;
    private Label Company;
    private Label Contact;
    private Label SalesRep;
    private Label CreditInfo;
    private Label Product;
    private Label UnitPrice;
    private NumberBox Quantity;
    private Label Total;
    private Label Delivery;
    private TextArea Note;
    private ToolbarText OrderFeedback;
    private Button CancelEdit;
    private Button SaveOrder;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            FilterOwner.setDataSource(BusinessData.customers(session()).stream()
                    .map(c -> Map.of("Id", c.ownerId(), "Name", c.owner())).distinct().toList());
            FilterOwner.dataBind();
            bindOrders(null);
        }
    }

    private static String money(int amount) {
        return String.format(Locale.ROOT, "¥ %,d", amount);
    }

    private void bindOrders(String selected) {
        Map<Integer, Customer> customers = BusinessData.customers(session()).stream()
                .collect(Collectors.toMap(Customer::id, Function.identity()));
        String keyword = hfAppliedKeyword.getText().toLowerCase(Locale.ROOT);
        String status = FilterStatus.getSelectedValue();
        String owner = FilterOwner.getSelectedValue();
        var matches = BusinessData.orders(session()).stream().filter(order -> {
            Customer customer = customers.get(order.customerId());
            return (status == null || status.isEmpty() || order.status().equals(status))
                    && (owner == null || owner.isEmpty() || customer.ownerId().equals(owner))
                    && (order.number().toLowerCase(Locale.ROOT).contains(keyword) || customer.name().contains(keyword)
                    || order.product().toLowerCase(Locale.ROOT).contains(keyword));
        });
        // 按原始日期或金额排序后再分页，避免把带千分位的金额当成文字比较。
        Comparator<Order> byColumn = "Amount".equals(Orders.getSortField())
                ? Comparator.comparingInt(Order::amount) : Comparator.comparing(Order::date);
        boolean ascending = "ASC".equals(Orders.getSortDirection());
        List<Order> rows = matches.sorted(ascending ? byColumn : byColumn.reversed()).toList();

        // 改数量可能改变按金额排序的位置。先找到该笔订单所在的页，再更新列表。
        Order target = rows.stream().filter(o -> o.number().equals(selected)).findFirst().orElse(null);
        int size = Orders.getPageSize();
        int page = target == null ? Orders.getPageIndex() : rows.indexOf(target) / size;
        page = Math.max(0, Math.min(page, (rows.size() - 1) / size));
        Orders.setPageIndex(page);
        List<Order> visible = rows.stream().skip((long) page * size).limit(size).toList();
        int total = rows.stream().mapToInt(Order::amount).sum();
        Orders.setTitle("销售订单  ·  " + rows.size() + " 笔　合计 " + money(total));
        Orders.setRecordCount(rows.size());
        Orders.setDataSource(visible.stream().map(o -> {
            Customer customer = customers.get(o.customerId());
            return Map.of("Number", o.number(), "Customer", customer.name(), "Amount", String.format(Locale.ROOT, "%,d", o.amount()),
                    "Status", o.status(), "Date", o.date(), "Owner", customer.owner(), "Product", o.product());
        }).toList());
        Orders.dataBind();
        Order current = target != null ? target : visible.stream().findFirst().orElse(null);
        Orders.setSelectedRowIDArray(current == null ? new String[0] : new String[] { current.number() });
        bindDetails(current, current == null ? null : customers.get(current.customerId()));
    }

    private void bindDetails(Order order, Customer customer) {
        boolean editable = order != null && order.editable();
        Details.setTitle(order == null ? "暂无匹配订单" : order.number() + "  ·  " + order.status());
        OrderKey.setText(order == null ? "" : order.number());
        OrderVersion.setText(order == null ? "" : String.valueOf(order.revision()));
        PriceValue.setText(order == null ? "" : String.valueOf(order.price()));
        Company.setText(customer == null ? "" : customer.code() + "  " + customer.name());
        CreditInfo.setText(customer == null ? "" : money(customer.limit() - customer.used())
                + (customer.pending() ? "　申请待审批" : ""));
        Contact.setText(customer == null ? "" : customer.contact() + "  " + customer.phone());
        SalesRep.setText(customer == null ? "" : customer.owner());
        Product.setText(order == null ? "" : order.product());
        UnitPrice.setText(order == null ? "" : money(order.price()));
        Quantity.setText(order == null ? "" : String.valueOf(order.quantity()));
        Total.setText(order == null ? "" : money(order.amount()));
        Delivery.setText(order == null ? "" : order.delivery());
        Note.setText(order == null ? "" : order.note());
        Quantity.setEnabled(editable);
        Note.setEnabled(editable);
        SaveOrder.setEnabled(editable);
        CancelEdit.setEnabled(editable);
        OrderFeedback.setText(order != null && !editable ? "仅供查看" : "");
        if (isPostBack()) {
            Quantity.clearInvalid();
            Note.clearInvalid();
            // 以本次加载的订单为准，供前端判断是否还有未保存的修改。
            Details.clearDirty();
        }
    }

    private Order findOrder(String number) {
        return BusinessData.orders(session()).stream().filter(o -> o.number().equals(number)).findFirst().orElse(null);
    }

    private void loadOrder(String number) {
        Order order = findOrder(number);
        Customer customer = BusinessData.customers(session()).stream()
                .filter(c -> order != null && c.id() == order.customerId()).findFirst().orElse(null);
        bindDetails(order, customer);
    }

    public void Orders_RowClick(Object sender, GridRowEventArgs e) {
        // 再点当前行的其他单元格时保留未保存的改动。
        if (!e.getRowID().equals(OrderKey.getText())) {
            loadOrder(e.getRowID());
        }
    }

    public void Orders_PageChanged(Object sender, EventArgs e) {
        bindOrders(null);
    }

    public void Filters_Changed(Object sender, EventArgs e) {
        // 记录生效的关键词，供翻页、排序和保存后重新查询时使用。
        hfAppliedKeyword.setText(Keyword.getText().trim());
        Orders.setPageIndex(0);
        bindOrders(null);
    }

    public void Orders_Sort(Object sender, GridSortEventArgs e) {
        Orders.setPageIndex(0);
        bindOrders(null);
    }

    public void CancelEdit_Click(Object sender, EventArgs e) {
        loadOrder(OrderKey.getText());
    }

    public void SaveOrder_Click(Object sender, EventArgs e) {
        Order order = findOrder(OrderKey.getText());
        if (order == null || !order.editable() || !String.valueOf(order.revision()).equals(OrderVersion.getText())) {
            bindOrders(OrderKey.getText());
            OrderFeedback.setText("请核对最新订单");
            return;
        }

        // 只接收数量和交付要求，金额由原订单的单价计算。
        if (!Quantity.getText().matches("[1-9][0-9]{0,2}")) {
            Quantity.markInvalid("请输入 1 至 999 之间的整数。");
            return;
        }
        if (Note.getText().length() > 120) {
            Note.markInvalid("交付要求不能超过 120 字。");
            return;
        }
        BusinessData.save(session(), order.edit(Integer.parseInt(Quantity.getText()), Note.getText().trim()));
        bindOrders(order.number());
        OrderFeedback.setText("已保存");
    }
}
