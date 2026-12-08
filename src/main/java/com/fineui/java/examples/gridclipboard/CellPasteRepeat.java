package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.examples.code.PageBase;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-clipboard/cell-paste-repeat")
public class CellPasteRepeat extends PageBase {
    Grid Grid1;
    TextArea txaWarehouseSource;
    TextArea txaShiftSource;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(rows());
            Grid1.dataBind();

            txaWarehouseSource.setValue("上海仓");
            txaShiftSource.setValue("早班\n"
                    + "晚班");
        }
    }

    private static List<Map<String, Object>> rows() {
        List<Map<String, Object>> orders = new ArrayList<>();
        for (int id = 101; id <= 108; id++) {
            orders.add(Map.of("Id", String.valueOf(id), "OrderNo", "DD-" + id,
                    "Warehouse", "待分配", "Shift", "待分配",
                    "Channel", id <= 104 ? "直营网店" : "企业直采", "Status", "待排班"));
        }
        return orders;
    }
}
