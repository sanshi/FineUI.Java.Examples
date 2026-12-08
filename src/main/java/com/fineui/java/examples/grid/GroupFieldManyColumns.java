package com.fineui.java.examples.grid;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.GroupField;
import com.fineui.java.core.controls.RenderField;
import com.fineui.java.core.enums.TextAlign;
import com.fineui.java.examples.code.GroupFieldManyColumnsGridData;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.MonthlyReportColumns;

/**
 * 多表头（大量列，列线对齐）（路由 {@code grid/group-field-many-columns}）：
 * 5 个锁定列 + 12 个月分组（每月「发货」18 列 +「开票」17 列），共 425 个叶子列，
 * 用于验证多级分组表头下表头与表体的竖线对齐。
 * 列是规整的循环结构、数量又大，所以不在模板里逐列声明，全部在这里用代码生成（模板里只留序号列）。
 */
@FineUIPage("grid/group-field-many-columns")
public class GroupFieldManyColumns extends PageBase {

    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            MonthlyReportColumns.addColumns(Grid1);
            Grid1.setDataSource(GroupFieldManyColumnsGridData.rows());
            Grid1.dataBind();
        }
    }

    public void btnCheckColumns_Click(Object sender, EventArgs e) {
        // 这些列只在首次加载时创建；普通回发必须能读到完整列树，而不只是模板中的序号列。
        int leafCount = countLeafColumns(Grid1.getColumns());
        showNotify("顶层列：" + Grid1.getColumns().size() + "，叶子列：" + leafCount);
    }

    private static int countLeafColumns(java.util.List<com.fineui.java.core.controls.GridColumn> columns) {
        int count = 0;
        for (com.fineui.java.core.controls.GridColumn column : columns) {
            count += column instanceof GroupField group ? countLeafColumns(group.getColumns()) : 1;
        }
        return count;
    }

}
