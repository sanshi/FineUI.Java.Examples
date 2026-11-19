package com.fineui.java.examples.dropdownlist;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/** 模拟业务范围过滤、稳定分页和按编号回显；正式项目由数据库执行查询和权限检查。 */
public final class DataUrlCustomers {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final List<Map<String, Object>> CUSTOMERS = IntStream.rangeClosed(1, 50000)
            .mapToObj(number -> {
                Map<String, Object> customer = new LinkedHashMap<>();
                customer.put("Id", String.format("C%05d", number));
                customer.put("Name", (number % 2 == 0 ? "深圳客户" : "上海客户") + String.format("%05d", number));
                customer.put("Enabled", number % 97 != 0);
                customer.put("Region", number % 2 == 0 ? "shenzhen" : "shanghai");
                return customer;
            }).toList();

    private DataUrlCustomers() {
    }

    private static List<Map<String, Object>> inScope(String source, String region, boolean basic) {
        if (source != null && !source.isEmpty() && !List.of("first", "second").contains(source)) {
            throw new IllegalArgumentException("客户来源不存在。");
        }
        if (region != null && !region.isEmpty() && !List.of("all", "shanghai", "shenzhen").contains(region)) {
            throw new IllegalArgumentException("客户地区不存在。");
        }
        List<Map<String, Object>> records = new ArrayList<>();
        List<Map<String, Object>> available = basic ? CUSTOMERS.subList(0, 20) : CUSTOMERS;
        for (Map<String, Object> customer : available) {
            if ("second".equals(source) && !"shenzhen".equals(customer.get("Region")))
            {
                continue;
            }
            if (region != null && !region.isEmpty() && !"all".equals(region) && !region.equals(customer.get("Region")))
            {
                continue;
            }
            Map<String, Object> record = new LinkedHashMap<>(customer);
            if ("second".equals(source))
            {
                record.put("Name", "分公司" + customer.get("Name"));
            }
            records.add(record);
        }
        return records;
    }

    public static Object query(String query, Integer pageIndex, Integer pageSize, String selectedValues,
            boolean basic, String source, String region) throws JsonProcessingException {
        List<Map<String, Object>> matches = inScope(source, region, basic);
        if (selectedValues != null) {
            JsonNode requested = MAPPER.readTree(selectedValues);
            if (requested == null || !requested.isArray() || requested.size() > 200) {
                throw new IllegalArgumentException("一次最多查询 200 个非空客户编号。");
            }
            List<String> values = new ArrayList<>();
            for (JsonNode value : requested) {
                if (!value.isTextual() || value.asText().isEmpty()) {
                    throw new IllegalArgumentException("客户编号必须是非空字符串。");
                }
                values.add(value.asText());
            }
            return Map.of("data", matches.stream().filter(item -> values.contains(item.get("Id"))).toList());
        }
        if (query != null && !query.isEmpty()) {
            matches = matches.stream().filter(item -> item.get("Name").toString().contains(query)).toList();
        }
        if (basic)
        {
            return matches;
        }
        int index = Math.max(0, pageIndex == null ? 0 : pageIndex);
        int size = Math.max(1, Math.min(200, pageSize == null ? 50 : pageSize));
        int offset = (int) Math.min(matches.size(), (long) index * size);
        return Map.of("recordCount", matches.size(), "data", matches.subList(offset, Math.min(matches.size(), offset + size)));
    }

    public static String readSelection(List<String> values) {
        return readSelection(values, null, null);
    }

    public static String readSelection(List<String> values, String source, String region) {
        if (values == null || values.isEmpty())
        {
            return "未选择客户";
        }
        if (values.size() > 200)
        {
            return "一次最多读取 200 个客户";
        }
        Map<Object, Map<String, Object>> available = inScope(source, region, false).stream()
                .collect(Collectors.toMap(item -> item.get("Id"), item -> item));
        List<Map<String, Object>> selected = new ArrayList<>();
        for (String value : values) {
            Map<String, Object> customer = available.get(value);
            if (customer == null || !Boolean.TRUE.equals(customer.get("Enabled")))
            {
                return "客户不存在或不可选择";
            }
            selected.add(customer);
        }
        return selected.stream().map(customer -> customer.get("Id") + "：" + customer.get("Name"))
                .collect(Collectors.joining("；"));
    }
}
