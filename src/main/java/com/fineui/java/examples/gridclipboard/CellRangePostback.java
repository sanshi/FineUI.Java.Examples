package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.ArrayList;

@FineUIPage("grid-clipboard/cell-range-postback")
public class CellRangePostback extends PageBase {
    Grid Grid1;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(CellRangeOrders.rows());
            Grid1.dataBind();
        }
    }

    public void btnReadSelection_Click(Object sender, EventArgs e) {
        var ranges = Grid1.getSelectedCellRanges();
        String[] current = Grid1.getSelectedCell();
        String startCell = current != null && current.length == 2 ? String.join(" / ", current) : "无";
        var lines = new ArrayList<String>();
        lines.add("起始单元格：" + startCell);
        lines.add("选区数量：" + ranges.size());

        // 例如行 105、118 与列 Quantity、Amount 组成四格，按行列顺序列出位置即可。
        for (int i = 0; i < ranges.size(); i++) {
            var range = ranges.get(i);
            var cells = new ArrayList<String>();
            for (String rowId : range.getRowIds()) {
                for (String columnId : range.getColumnIds()) {
                    cells.add(rowId + " / " + columnId);
                }
            }

            lines.add("选区 " + (i + 1) + "（" + cells.size() + " 格）：" + String.join("、", cells));
        }

        labResult.setText(String.join("\n", lines));
    }
}
