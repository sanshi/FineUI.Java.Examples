package com.fineui.java.examples.gridexport;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/** 保留示例站的主题和生命周期，由各页决定如何加载和下载数据。 */
public abstract class ExcelExamplePage extends PageBase {
    Grid Grid1;
    private List<DemoOrder> rows;

    public List<DemoOrder> getRows() {
        return rows;
    }

    public void Page_Load(Object sender, EventArgs event) {
        if (isPostBack() || Grid1 == null) {
            return;
        }

        bindGrid();
    }

    abstract void download(HttpServletRequest request, HttpServletResponse response) throws IOException;

    protected void bindGrid() {
        rows = visibleRows();
        Grid1.setDataSource(rows);
        Grid1.dataBind();
    }

    protected List<DemoOrder> visibleRows() {
        return ExcelExampleData.orderRows();
    }

    protected static HttpServletRequest request() {
        return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
    }
}
