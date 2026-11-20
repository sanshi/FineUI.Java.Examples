package com.fineui.java.examples.gridexport;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/** 保留示例站的主题和生命周期，由各页决定如何加载和下载数据。 */
public abstract class ExcelExamplePage extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs event) {
        if (isPostBack() || Grid1 == null) {
            return;
        }

        configureGrid(Grid1);
        Grid1.setDataSource(visibleRows());
        Grid1.dataBind();
    }

    abstract void download(ExcelDownloadRequest request, HttpServletResponse response) throws IOException;

    protected void configureGrid(Grid grid) {}

    protected List<Map<String, Object>> visibleRows() {
        return ExcelExampleData.page(readOrders(getCustomer(), getSort(), getVariant()), getPageIndex());
    }

    protected List<Map<String, Object>> readOrders(String customer, String sort, String variant) {
        return ExcelExampleData.orderRows(customer, sort, 5);
    }

    public String getCustomer() {
        return "C002".equals(request().getParameter("customer")) ? "C002" : "C001";
    }

    public String getSort() {
        return "id";
    }

    public String getVariant() {
        return "";
    }

    public int getPageIndex() {
        return 0;
    }

    protected int readPageIndex() {
        return switch (ExcelDownloadRequest.parameter(request(), "pageIndex")) {
            case "1" -> 1;
            case "2" -> 2;
            default -> 0;
        };
    }

    protected static HttpServletRequest request() {
        return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
    }
}
