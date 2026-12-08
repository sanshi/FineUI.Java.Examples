package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-clipboard/multi-range-postback")
public class MultiRangePostback extends PageBase {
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

        // 每块的行数和列数可以不同，例如先复核两笔订单的数量和金额，再单独复核第三笔的备注。
        var result = new StringBuilder("读取结果：活动格：").append(String.join(" / ", current)).append("。");
        for (int i = 0; i < ranges.size(); i++) {
            var range = ranges.get(i);
            result.append("第 ").append(i + 1).append(" 块：行 ").append(String.join("、", range.getRowIds()))
                    .append("；列 ").append(String.join("、", range.getColumnIds())).append("。");
        }
        labResult.setText(result.toString());
    }
}
