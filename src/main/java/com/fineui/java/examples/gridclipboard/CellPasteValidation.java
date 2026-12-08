package com.fineui.java.examples.gridclipboard;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.examples.code.PageBase;

import java.util.List;
import java.util.Map;

@FineUIPage("grid-clipboard/cell-paste-validation")
public class CellPasteValidation extends PageBase {
    Grid Grid1;
    TextArea txaInvalidSource;
    TextArea txaValidSource;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(rows());
            Grid1.dataBind();

            txaInvalidSource.setValue("11\t999\t一号货架\n"
                    + "19\t999\t二号货架\n"
                    + "三件\t999\t三号货架");
            txaValidSource.setValue("11\t999\t一号货架\n"
                    + "19\t999\t二号货架\n"
                    + "28\t999\t三号货架");
        }
    }

    private static List<Map<String, Object>> rows() {
        return List.of(
                Map.of("Id", "101", "Product", "标签纸", "Counted", 10, "Book", 12, "Remark", "待复核", "Location", "A 区"),
                Map.of("Id", "102", "Product", "文件夹", "Counted", 20, "Book", 21, "Remark", "待复核", "Location", "A 区"),
                Map.of("Id", "103", "Product", "记号笔", "Counted", 30, "Book", 31, "Remark", "待复核", "Location", "A 区"),
                Map.of("Id", "104", "Product", "装订夹", "Counted", 35, "Book", 35, "Remark", "已核对", "Location", "B 区"),
                Map.of("Id", "105", "Product", "快递袋", "Counted", 48, "Book", 50, "Remark", "待复核", "Location", "B 区"),
                Map.of("Id", "106", "Product", "封箱胶带", "Counted", 24, "Book", 24, "Remark", "已核对", "Location", "B 区"),
                Map.of("Id", "107", "Product", "凭证盒", "Counted", 13, "Book", 15, "Remark", "待复核", "Location", "C 区"),
                Map.of("Id", "108", "Product", "热敏纸", "Counted", 21, "Book", 21, "Remark", "已核对", "Location", "C 区"));
    }
}
