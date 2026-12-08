package com.fineui.java.examples.code;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** 收藏树在当前会话中保存的标题和各目录直接子项顺序。 */
public record TreeDemoState(int version, Map<String, String> titles, Map<String, List<String>> orders,
                            Map<String, Object> lastChanges)
        implements Serializable {
    public static TreeDemoState initial(boolean moving) {
        return new TreeDemoState(0,
                Map.of("china", moving ? "常用地点" : "中国", "henan", moving ? "河南收藏" : "河南省",
                        "anhui", moving ? "安徽收藏" : "安徽省", "zhumadian", "驻马店市",
                        "luohe", "漯河市", "hefei", "合肥市", "golden", "金色池塘小区"),
                Map.of("china", List.of("henan", "anhui"), "henan", List.of("zhumadian", "luohe"),
                        "anhui", List.of("hefei"), "hefei", List.of("golden")), Map.of());
    }

    public Map<String, Object> snapshot() {
        return Map.of("version", version, "titles", titles, "orders", orders);
    }

    public TreeDemoState apply(Map<String, Object> changes, int submittedVersion, boolean moving) {
        if (changes == null || !(changes.get("renamed") instanceof List<?> names)
                || !(changes.get("childOrders") instanceof List<?> parents)
                || (moving ? !names.isEmpty() : !parents.isEmpty())) {
            return null;
        }
        if (submittedVersion < 0) {
            return null;
        }
        if (submittedVersion != version) {
            // 只有最近一次已成功接收的相同请求可重复确认；其他过期的修改需重新读取。
            return submittedVersion == version - 1 && lastChanges.equals(changes) ? this : null;
        }
        var newTitles = new HashMap<>(titles);
        var newOrders = new HashMap<>(orders);
        var seen = new HashSet<String>();
        for (var item : names) {
            if (!(item instanceof Map<?, ?> row) || !(row.get("id") instanceof String id)
                    || !(row.get("text") instanceof String text) || !titles.containsKey(id)
                    || !seen.add(id) || text.isBlank() || text.length() > 100) {
                return null;
            }
            newTitles.put(id, text);
        }
        seen.clear();
        for (var item : parents) {
            if (!(item instanceof Map<?, ?> row) || !row.containsKey("parentId")
                    || !(row.get("childIds") instanceof List<?> ids)) {
                return null;
            }
            if (row.get("parentId") == null) {
                if (!seen.add("") || !ids.equals(List.of("china"))) {
                    return null;
                }
                continue;
            }
            if (!(row.get("parentId") instanceof String id) || !orders.containsKey(id) || !seen.add(id)) {
                return null;
            }
            var children = new ArrayList<String>();
            for (Object child : ids) {
                if (!(child instanceof String childId)) {
                    return null;
                }
                children.add(childId);
            }
            newOrders.put(id, children);
        }

        // 新旧父目录同时应用到副本，再核对每个地点都从根可达且只出现一次。
        seen.clear();
        if (!visit("china", newOrders, seen) || seen.size() != titles.size()) {
            return null;
        }
        if (newOrders.equals(orders) && newTitles.equals(titles)) {
            return this;
        }
        return new TreeDemoState(version + 1, newTitles, newOrders, Map.of("renamed", names, "childOrders", parents));
    }

    private boolean visit(String id, Map<String, List<String>> allOrders, Set<String> seen) {
        if (!titles.containsKey(id) || !seen.add(id)) {
            return false;
        }
        for (String child : allOrders.getOrDefault(id, List.of())) {
            if (!visit(child, allOrders, seen)) {
                return false;
            }
        }
        return true;
    }
}
