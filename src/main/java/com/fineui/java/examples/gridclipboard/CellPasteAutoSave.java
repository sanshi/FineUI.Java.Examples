package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.examples.code.PageBase;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-clipboard/cell-paste-auto-save")
public class CellPasteAutoSave extends PageBase {
    private static final String SESSION_KEY = "GridClipboard.CellPasteAutoSave.Orders";
    private static final List<String> EDITABLE_FIELDS = List.of("Code", "Quantity", "Amount", "Remark");

    Grid Grid1;
    Label labResult;
    TextArea txaPasteSource;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(getOrders());
            Grid1.dataBind();

            // 样本文本保留编号 00011 的前导零，粘贴时按制表符分列、换行符分行。
            txaPasteSource.setValue("00011\t11\t110.25\t上海仓\n"
                    + "00012\t12\t120.25\t南京仓\n"
                    + "00013\t13\t130.25\t杭州仓\n"
                    + "00014\t14\t140.25\t苏州仓\n"
                    + "00015\t15\t150.25\t合肥仓");
        }
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> getOrders() {
        Object saved = session().getAttribute(SESSION_KEY);
        if (saved != null) {
            return (List<Map<String, Object>>) saved;
        }

        return CellPasteOrders.rows();
    }

    public void Grid1_AfterEdit(Object sender, EventArgs e) {
        List<Map<String, Object>> orders = new ArrayList<>();
        for (Map<String, Object> original : getOrders()) {
            orders.add(new LinkedHashMap<>(original));
        }
        int orderCount = 0;
        int cellCount = 0;

        // 一笔订单可能只改了数量，按 ID 和可编辑字段更新，保留其余原值。
        for (Map<String, Object> change : Grid1.getModifiedData()) {
            Map<String, Object> order = findRowById(orders, String.valueOf(change.get("id")));
            if (order == null || !"modified".equals(change.get("status"))
                    || !(change.get("values") instanceof Map<?, ?> values)) {
                continue;
            }

            for (String field : EDITABLE_FIELDS) {
                if (values.containsKey(field)) {
                    order.put(field, values.get(field));
                    cellCount++;
                }
            }
            orderCount++;
        }

        session().setAttribute(SESSION_KEY, orders);
        Grid1.setDataSource(orders);
        Grid1.dataBind();
        labResult.setText("保存结果：已保存 " + orderCount + " 笔订单、" + cellCount + " 个单元格。");
    }
}
