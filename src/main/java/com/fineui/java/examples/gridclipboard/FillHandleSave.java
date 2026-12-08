package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-clipboard/fill-handle-save")
public class FillHandleSave extends PageBase {
    private static final String SESSION_KEY = "GridClipboard.FillHandleSave.Schedule";
    private static final List<String> EDITABLE_FIELDS = List.of("Shift", "Quantity");

    Grid Grid1;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(getSchedule());
            Grid1.dataBind();
        }
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> getSchedule() {
        Object saved = session().getAttribute(SESSION_KEY);
        if (saved != null) {
            return (List<Map<String, Object>>) saved;
        }

        return FillScheduleData.rows();
    }

    public void Grid1_AfterEdit(Object sender, EventArgs e) {
        List<Map<String, Object>> schedule = new ArrayList<>();
        for (Map<String, Object> original : getSchedule()) {
            schedule.add(new LinkedHashMap<>(original));
        }
        int dayCount = 0;
        int cellCount = 0;

        // 一天排班可能只改了数量，按 ID 和可编辑字段更新，保留其余原值。
        for (Map<String, Object> change : Grid1.getModifiedData()) {
            Map<String, Object> day = findRowById(schedule, String.valueOf(change.get("id")));
            if (day == null || !"modified".equals(change.get("status"))
                    || !(change.get("values") instanceof Map<?, ?> values)) {
                continue;
            }

            for (String field : EDITABLE_FIELDS) {
                if (values.containsKey(field)) {
                    day.put(field, values.get(field));
                    cellCount++;
                }
            }
            dayCount++;
        }

        session().setAttribute(SESSION_KEY, schedule);
        Grid1.setDataSource(schedule);
        Grid1.dataBind();
        labResult.setText("保存结果：已保存 " + dayCount + " 天排班、" + cellCount + " 个单元格。");
    }
}
