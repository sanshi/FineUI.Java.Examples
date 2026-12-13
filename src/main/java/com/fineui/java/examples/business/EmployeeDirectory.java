package com.fineui.java.examples.business;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridRowEventArgs;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.examples.business.BusinessData.Customer;
import com.fineui.java.examples.business.BusinessData.Order;
import com.fineui.java.examples.code.PageBase;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@FineUIPage("business/employee-directory")
public class EmployeeDirectory extends PageBase {
    private TextBox SearchStaff;
    private DropDownList Department;
    private Grid Staff;
    private Grid Details;
    private Label Person;
    private Label Phone;
    private Label Email;
    private Label Accounts;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindTeam(null);
        }
    }

    public void Filter_Changed(Object sender, EventArgs e) {
        String[] ids = Staff.getSelectedRowIDArray();
        bindTeam(ids.length == 0 ? null : ids[0]);
    }

    public void Staff_RowClick(Object sender, GridRowEventArgs e) {
        bindTeam(e.getRowID());
    }

    private void bindTeam(String selected) {
        var customers = BusinessData.customers(session());
        var owners = customers.stream().collect(Collectors.toMap(Customer::id, Customer::ownerId));
        var orders = BusinessData.orders(session()).stream().collect(Collectors.groupingBy(o -> owners.get(o.customerId())));
        String query = SearchStaff.getValue().trim().toLowerCase(Locale.ROOT);
        String team = Department.getSelectedValue();
        var employees = BusinessData.employees(customers).stream()
                .filter(p -> team == null || team.isEmpty() || p.team().equals(team))
                .filter(p -> Stream.of(p.id(), p.name(), p.phone(), p.email(), p.role())
                        .anyMatch(s -> s.toLowerCase(Locale.ROOT).contains(query))).toList();

        // 每次都从筛选后的员工中选取，避免空列表旁保留上一个人的联系方式。
        var current = employees.stream().filter(p -> p.id().equals(selected)).findFirst()
                .orElse(employees.isEmpty() ? null : employees.get(0));
        Staff.setDataSource(employees.stream().map(p -> {
            var rows = orders.getOrDefault(p.id(), List.of());
            return Map.of("Id", p.id(), "Name", p.name(), "Team", p.team(), "Role", p.role(), "Phone", p.phone(),
                    "Avatar", p.avatar(), "Count", rows.size(),
                    "Sales", BusinessData.money(rows.stream().mapToInt(Order::amount).sum()));
        }).toList());
        Staff.dataBind();
        Staff.setSelectedRowIDArray(current == null ? new String[0] : new String[] { current.id() });

        Person.setText(current == null ? "暂无匹配员工" : current.name() + " · " + current.id());
        Phone.setText(current == null ? "" : current.phone());
        Email.setText(current == null ? "" : current.email());
        Accounts.setText(current == null ? "" : customers.stream().filter(c -> c.ownerId().equals(current.id()))
                .map(Customer::name).collect(Collectors.joining("、")));
        List<Order> rows = current == null ? List.of() : orders.getOrDefault(current.id(), List.of());
        BusinessData.bindOrderLines(Details, session(), rows, current == null ? "负责订单" : current.name() + "的订单");
    }
}
