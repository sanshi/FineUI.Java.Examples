package com.fineui.java.examples.gridexport;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.examples.code.StudentGridData;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/** 首屏和下载用同一查询，未提交的表单条件不会进入导出。 */
public abstract class ExcelExamplePage extends PageBase {
    Grid Grid1;
    private final String scenario;

    protected ExcelExamplePage(String scenario) {
        this.scenario = scenario;
    }

    public void Page_Load(Object sender, EventArgs event) {
        if (isPostBack() || Grid1 == null) {
            return;
        }
        if (StudentExcelExport.matches(scenario)) {
            Grid1.setDataSource(StudentGridData.rows());
            Grid1.dataBind();
            return;
        }

        List<Map<String, Object>> rows = ExcelExampleData.page(
                ExcelExampleData.query(scenario, getCustomer(), getSort(), getVariant()), getPageIndex());
        if (scenario.equals("RowNumbers")) {
            ExcelExampleData.numberRows(rows, 0);
        }
        if (scenario.equals("ColumnTitles")) {
            Grid1.findColumn("Amount").setHeaderText(ExcelExampleData.title("Amount", getVariant()));
        }
        Grid1.setDataSource(rows);
        Grid1.dataBind();
    }

    public String getCustomer() {
        return "C002".equals(request().getParameter("customer")) ? "C002" : "C001";
    }

    public String getSort() {
        return scenario.equals("QueryAndSort") ? "amount" : "id";
    }

    public String getVariant() {
        String variant = request().getParameter("variant");
        if (scenario.equals("ColumnTitles") && "tax".equals(variant)) {
            return "tax";
        }
        return (scenario.equals("EmptyValues") || scenario.equals("MapRows")) && "empty".equals(variant) ? "empty" : "";
    }

    public int getPageIndex() {
        String page = request().getParameter("pageIndex");
        if (scenario.equals("CurrentPageAndAll") || scenario.equals("RowNumbers")) {
            if ("1".equals(page)) {
                return 1;
            }
            if ("2".equals(page)) {
                return 2;
            }
        }
        return 0;
    }

    private static HttpServletRequest request() {
        return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
    }
}
