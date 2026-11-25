package com.fineui.java.examples.mobile.datalist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.IconHelper;
import com.fineui.java.core.controls.DataList;
import com.fineui.java.examples.code.DataSourceUtil;
import com.fineui.java.examples.mobile.MobilePageBase;
import org.springframework.web.util.HtmlUtils;

import java.util.Map;

/**
 * 移动端列表跳转详情页（路由 {@code mobile/data-list/data-list-link-to-panel}）：每项渲染为可点链接（带右侧箭头），
 * 点击由客户端拦截，把该项信息填入 Panel2 并左滑进入详情，后退右滑返回。
 */
@FineUIPage("mobile/data-list/data-list-link-to-panel")
public class DataListLinkToPanel extends MobilePageBase {

    DataList DataList1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            loadData();
        }
    }

    private void loadData() {
        DataList1.clearData();
        for (Map<String, Object> row : DataSourceUtil.getCountryTable()) {
            String iconUrl = IconHelper.resolveUrl("/res/icon/flag_" + row.get("Image") + ".png");
            String name = String.valueOf(row.get("Name"));
            String description = String.valueOf(row.get("Desc"));
            String display = String.format(DATALIST_ITEM_TEMPLATE,
                    HtmlUtils.htmlEscape(iconUrl), HtmlUtils.htmlEscape(name), HtmlUtils.htmlEscape(description));
            DataList1.addItem(name, String.valueOf(row.get("Id")), true, false, null, "#", null, true,
                    display, Map.of("imageUrl", iconUrl, "description", description));
        }
    }
}
