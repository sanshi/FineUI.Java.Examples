package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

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
        if (ranges.isEmpty() || current == null || current.length != 2) {
            labResult.setText("读取结果：尚未选择单元格。");
            return;
        }

        // 连续选区示例只读活动块，使起选格和下列行列标识始终对应同一块。
        var range = ranges.get(ranges.size() - 1);
        String result = "读取结果：起选格：" + String.join(" / ", current)
                + "。行：" + String.join("、", range.getRowIds())
                + "。列：" + String.join("、", range.getColumnIds()) + "。";
        if (ranges.size() > 1) {
            result += "另有 " + (ranges.size() - 1) + " 个选区，可在“后台读取复核选区”查看全部位置。";
        }
        labResult.setText(result);
    }
}
