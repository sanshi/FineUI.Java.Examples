package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("grid-clipboard/cell-paste-from-excel")
public class CellPasteFromExcel extends PageBase {
    Grid Grid1;
    TextArea txaPasteSource;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(CellPasteOrders.rows());
            Grid1.dataBind();

            // 样本文本保留编号 00123 的前导零，粘贴时按制表符分列、换行符分行。
            txaPasteSource.setValue("00123\t12\t1234.50\t上海仓\n"
                    + "00124\t8\t260.00\t杭州仓\n"
                    + "00125\t5\t99.50\t苏州仓");
        }
    }
}
