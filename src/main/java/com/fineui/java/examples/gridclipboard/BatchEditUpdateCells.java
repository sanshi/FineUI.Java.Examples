package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

import java.util.List;
import java.util.Map;

@FineUIPage("grid-clipboard/batch-edit-update-cells")
public class BatchEditUpdateCells extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(List.of(
                    row("101", "笔记本", 5, 12),
                    row("102", "文件夹", 2, 8),
                    row("103", "订书机", 3, 18),
                    row("104", "中性笔", 4, 3)));
            Grid1.dataBind();
        }
    }

    private static Map<String, Object> row(String id, String product, int quantity, int unitPrice) {
        return Map.of(
                "Id", id,
                "Product", product,
                "Quantity", quantity,
                "UnitPrice", unitPrice,
                "Amount", quantity * unitPrice);
    }
}
