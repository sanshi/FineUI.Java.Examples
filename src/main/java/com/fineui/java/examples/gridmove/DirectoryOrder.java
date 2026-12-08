package com.fineui.java.examples.gridmove;

import com.fineui.java.examples.code.Json;
import com.fineui.java.examples.gridurl.FileTreeData;
import jakarta.servlet.http.HttpSession;
import tools.jackson.databind.JsonNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** 为三个行拖拽示例保存目录快照。名称、文件类型、大小和日期始终从原数据源读取。 */
final class DirectoryOrder {
    enum Mode { SIBLINGS, REPARENT, PROTECT_COMMON }

    private DirectoryOrder() {
    }

    private static String sessionKey(Mode mode) {
        return "GridMove.DirectoryOrder." + mode.name();
    }

    static List<Map<String, Object>> load(HttpSession session, Mode mode) {
        var original = FileTreeData.all();
        if (session.getAttribute(sessionKey(mode)) instanceof String json) {
            // 保存时已按该页规则校验。刷新只还原顺序与父目录；数据源后来增加或删除文件时回到原目录。
            var saved = apply(original, Json.parse(json), Mode.REPARENT);
            if (saved != null) {
                return saved;
            }
        }
        return original;
    }

    static boolean save(HttpSession session, Mode mode, String argument) {
        JsonNode rows;
        try {
            rows = Json.parse(argument).path("rows");
        } catch (IllegalArgumentException ex) {
            return false;
        }
        synchronized (session) {
            // 多个标签页同时保存时，以最近一次成功保存的父目录为准。例如已移出 common 的文件不能再移回。
            if (apply(load(session, mode), rows, mode) == null) {
                return false;
            }
            session.setAttribute(sessionKey(mode), rows.toString());
            return true;
        }
    }

    private static List<Map<String, Object>> apply(List<Map<String, Object>> current, JsonNode rows, Mode mode) {
        if (!rows.isArray() || rows.size() != current.size()) {
            return null;
        }
        var remaining = new HashMap<String, Map<String, Object>>();
        for (var row : current) {
            remaining.put(row.get("Id").toString(), row);
        }

        var folders = new ArrayDeque<String>();
        var ordered = new ArrayList<Map<String, Object>>(rows.size());
        for (var entry : rows) {
            var idNode = entry.path("id");
            var parentNode = entry.path("parentId");
            if (!entry.isObject() || entry.size() != 2 || !idNode.isString()
                    || !(parentNode.isString() || parentNode.isNull())) {
                return null;
            }
            String id = idNode.asString();
            String parent = parentNode.isNull() ? null : parentNode.asString();
            var row = remaining.remove(id);
            if (row == null) {
                return null;
            }

            // 前序快照中，父目录只能是当前路径里的文件夹。走到下一个根节点后，
            // 之前的目录已经结束，后面不能再补写它的子项；文件、自身、后代也不能充当父节点。
            while (!folders.isEmpty() && !folders.peek().equals(parent)) {
                folders.pop();
            }
            if (parent != null && folders.isEmpty()) {
                return null;
            }

            String previousParent = row.get("ParentId").toString();
            boolean changedParent = !Objects.equals(parent, "-1".equals(previousParent) ? null : previousParent);
            if (changedParent && (mode == Mode.SIBLINGS || mode == Mode.PROTECT_COMMON && "200".equals(parent))) {
                return null;
            }
            var restored = new LinkedHashMap<>(row);
            restored.put("ParentId", parent == null ? -1 : Integer.parseInt(parent));
            ordered.add(restored);
            if ("文件夹".equals(row.get("Type"))) {
                folders.push(id);
            }
        }
        return ordered;
    }
}
