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
 * 移动端分组列表 + 条件箭头页（路由 {@code mobile/data-list/data-list-link-to-panel-group-arrow}）：分组显示，
 * 「中国」项用特殊模板且不可点（无链接、无箭头）；其余项可点，仅「欧洲」组的项显示右侧箭头。
 */
@FineUIPage("mobile/data-list/data-list-link-to-panel-group-arrow")
public class DataListLinkToPanelGroupArrow extends MobilePageBase {

    /** 页面私有模板：描述行多一个 {@code china} 类（长文本换行显示），供「中国」项使用。 */
    private static final String DATALIST_ITEM_TEMPLATE_CHINA =
            "<table class=\"item-table\"><tr><td><img class=\"item-img\" src=\"%s\"><div class=\"item-text\">%s</div><div class=\"item-desc china\">%s</div></td></tr></table>";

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
            String description = String.valueOf(row.get("Desc"));
            String name = String.valueOf(row.get("Name"));
            String groupName = String.valueOf(row.get("Group"));

            boolean opensDetails = !"中国".equals(name);
            String template = opensDetails ? DATALIST_ITEM_TEMPLATE : DATALIST_ITEM_TEMPLATE_CHINA;
            String display = String.format(template,
                    HtmlUtils.htmlEscape(iconUrl), HtmlUtils.htmlEscape(name), HtmlUtils.htmlEscape(description));

            // 只有可打开详情的项目才附带国旗地址和介绍，欧洲组同时显示箭头。
            String navigateUrl = opensDetails ? "#" : null;
            boolean showArrow = opensDetails && "欧洲".equals(groupName);
            Map<String, String> attrs = opensDetails ? Map.of("imageUrl", iconUrl, "description", description) : null;
            DataList1.addItem(name, String.valueOf(row.get("Id")), true, false, groupName,
                    navigateUrl, null, showArrow, display, attrs);
        }
    }
}
