package com.fineui.java.examples.business;

import com.fineui.java.core.controls.Grid;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 业务页面按内部编号关联客户。修改客户编码不影响历史订单。
 * 固定的演示数据按需生成，只有改动过的记录写入当前会话。
 */
final class BusinessData {
    private BusinessData() {
    }

    record Customer(int id, String name, String code, String contact, String phone, String address,
                    boolean sameAddress, String billing, String ownerId, String owner, int limit, int used,
                    int requested, String term, String reason, boolean pending, int revision) {
        int ceiling() {
            return limit > 100000 ? 300000 : 100000;
        }

        String tier() {
            return limit > 100000 ? "战略客户" : "标准客户";
        }
    }

    record Employee(String id, String name, String team, String role, String phone, String email, String avatar,
                    Integer serviceCustomerId) {
        // 销售员按工号关联，客服和交付人员按服务的客户关联，不改变订单销售归属。
        boolean handles(Customer customer) {
            return serviceCustomerId == null ? id.equals(customer.ownerId()) : serviceCustomerId == customer.id();
        }
    }

    static List<Employee> employees(List<Customer> customers) {
        var names = customers.stream().collect(Collectors.toMap(Customer::ownerId, Customer::owner, (a, b) -> a));
        return List.of(
                new Employee("S101", names.get("S101"), "行业销售部", "客户经理", "13800001101", "zhou.ning@example.com", "male/1.jpg", null),
                new Employee("S102", names.get("S102"), "渠道销售部", "渠道主管", "13800001102", "xu.ran@example.com", "female/2.jpg", null),
                new Employee("S103", names.get("S103"), "行业销售部", "销售主管", "13800001103", "lin.jia@example.com", "male/3.jpg", null),
                new Employee("S104", names.get("S104"), "渠道销售部", "渠道经理", "13800001104", "hu.min@example.com", "female/4.jpg", null),
                new Employee("S105", "方悦", "客户服务部", "服务主管", "13800001105", "fang.yue@example.com", "female/5.jpg", 1),
                new Employee("S106", "高远", "客户服务部", "客户专员", "13800001106", "gao.yuan@example.com", "male/6.jpg", 2),
                new Employee("S107", "沈清", "客户服务部", "售后专员", "13800001107", "shen.qing@example.com", "female/7.jpg", 3),
                new Employee("S108", "梁辰", "客户服务部", "客户专员", "13800001108", "liang.chen@example.com", "male/8.jpg", 4),
                new Employee("S109", "赵航", "项目交付部", "交付主管", "13800001109", "zhao.hang@example.com", "male/9.jpg", 5),
                new Employee("S110", "罗晴", "项目交付部", "项目经理", "13800001110", "luo.qing@example.com", "female/10.jpg", 6),
                new Employee("S111", "顾晨", "项目交付部", "实施顾问", "13800001111", "gu.chen@example.com", "male/11.jpg", 7),
                new Employee("S112", "唐琳", "项目交付部", "项目经理", "13800001112", "tang.lin@example.com", "female/12.jpg", 8));
    }

    record Order(String number, int customerId, String sku, String productName, int price, int quantity, String status,
                 String date, String delivery, String note, int revision) {
        String product() {
            return productName + " " + sku;
        }

        int month() {
            return Integer.parseInt(date.substring(5, 7));
        }

        int quarter() {
            return (month() - 1) / 3 + 1;
        }

        int amount() {
            return price * quantity;
        }

        boolean editable() {
            return "待审核".equals(status) || "待发货".equals(status);
        }

        Order edit(int newQuantity, String newNote) {
            return new Order(number, customerId, sku, productName, price, newQuantity, status,
                    date, delivery, newNote, revision + 1);
        }
    }

    private record Product(String sku, String name, int price) {
    }

    private static Customer seed(int id, String name, String contact, String phone, String address,
                                 String ownerId, String owner, int limit, int used) {
        return new Customer(id, name, String.format(Locale.ROOT, "C%03d", id), contact, phone, address,
                true, address, ownerId, owner, limit, used, limit + 20000, "30", "季度备货增加，申请调整采购额度。", false, 0);
    }

    static List<Customer> customers(HttpSession session) {
        List<Customer> samples = List.of(
                seed(1, "杭州远景电子", "陈晓明", "13900002101", "杭州市滨江区云创路 26 号", "S101", "周宁", 50000, 32600),
                seed(2, "苏州嘉禾自动化", "王雅婷", "13900002102", "苏州市吴中区云创路 41 号", "S102", "许然", 120000, 78500),
                seed(3, "南京卓远工业", "徐立", "13900002103", "南京市江宁区云创路 56 号", "S103", "林嘉", 80000, 54100),
                seed(4, "深圳维新智控", "齐文静", "13900002104", "深圳市南山区云创路 71 号", "S104", "胡敏", 160000, 93200),
                seed(5, "上海瀚林精工", "陆嘉", "13900002105", "上海市浦东区云创路 86 号", "S101", "周宁", 50000, 32600),
                seed(6, "宁波华茂机电", "李桐", "13900002106", "宁波市鄞州区云创路 101 号", "S102", "许然", 120000, 78500),
                seed(7, "合肥松川科技", "汪晨", "13900002107", "合肥市蜀山区云创路 116 号", "S103", "林嘉", 80000, 54100),
                seed(8, "广州德威仪器", "郑芮", "13900002108", "广州市黄埔区云创路 131 号", "S104", "胡敏", 160000, 93200));
        return samples.stream().map(c -> {
            Object saved = session.getAttribute("Business.Customer." + c.id());
            return saved instanceof Customer current ? current : c;
        }).toList();
    }

    static List<Order> orders(HttpSession session) {
        List<Product> products = List.of(
                new Product("IC-800", "工业控制器", 1280),
                new Product("P32", "光电传感器", 385),
                new Product("DA-16", "数据采集器", 1680),
                new Product("SD-5", "伺服驱动器", 2350),
                new Product("HMI-7", "触控面板", 1180),
                new Product("TM-08", "温度模块", 650));
        String[] statuses = { "待审核", "待发货", "已发货", "已完成" };
        String[] notes = { "到货前一天联系仓库，随货附质检报告。", "分箱贴标，送至一号库。", "整单发货，附装箱清单。", "收货时间为工作日 9:00 至 17:00。" };
        List<Order> result = new ArrayList<>();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyMMdd", Locale.ROOT);
        // 固定演示日期。每轮轮换产品和状态，让每位客户都有不同阶段的订单。
        for (int i = 0; i < 48; i++) {
            // 前 13 笔保留每日样本，其余按九天间隔回溯，便于核对四个季度。
            int daysAgo = i <= 12 ? i : 12 + (i - 12) * 9;
            LocalDate date = LocalDate.of(2026, 12, 11).minusDays(daysAgo);
            String number = "SO" + date.format(format) + String.format(Locale.ROOT, "%02d", 48 - i);
            if (session.getAttribute("Business.Order." + number) instanceof Order saved) {
                result.add(saved);
                continue;
            }
            Product product = products.get((i + i / 8) % products.size());
            result.add(new Order(number, i % 8 + 1, product.sku(), product.name(), product.price(), 10 + i * 7 % 37,
                    statuses[(i + i / 8) % 4], date.toString(), date.plusDays(7 + i % 5).toString(), notes[i % 4], 0));
        }
        return result;
    }

    static String money(int amount) {
        return String.format(Locale.ROOT, "¥ %,d", amount);
    }

    // 复核、通讯录和分析页使用相同的订单明细列，按客户内部编号关联最新资料。
    static void bindOrderLines(Grid grid, HttpSession session, List<Order> orders, String caption) {
        var customers = customers(session).stream().collect(Collectors.toMap(Customer::id, Function.identity()));
        grid.setTitle(caption + "　" + orders.size() + " 笔　合计 " + money(orders.stream().mapToInt(Order::amount).sum()));
        grid.setDataSource(orders.stream().map(o -> {
            Customer customer = customers.get(o.customerId());
            return Map.of("Number", o.number(), "Customer", customer.name(), "Product", o.product(), "Quantity", o.quantity(),
                    "Amount", o.amount(), "Date", o.date(), "Owner", customer.owner(), "Status", o.status());
        }).toList());
        grid.dataBind();
    }

    static void save(HttpSession session, Customer customer) {
        session.setAttribute("Business.Customer." + customer.id(), customer);
    }

    static void save(HttpSession session, Order order) {
        session.setAttribute("Business.Order." + order.number(), order);
    }
}
