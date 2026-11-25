package com.fineui.java.examples.datalist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.IconHelper;
import com.fineui.java.core.controls.DataList;
import com.fineui.java.examples.code.DataSourceUtil;
import com.fineui.java.examples.code.PageBase;
import org.springframework.web.util.HtmlUtils;

import java.util.Map;

@FineUIPage("data-list/data-list-image-text")
public class DataListImageText extends PageBase {
    DataList DataListCountries;

    public void Page_Load(Object sender, EventArgs e) {
        if (isPostBack()) {
            return;
        }

        for (Map<String, Object> row : DataSourceUtil.getCountryTable()) {
            String value = row.get("Id").toString();
            String name = row.get("Name").toString();
            String description = row.get("Desc").toString();
            String imageUrl = IconHelper.resolveUrl("/res/icon/flag_" + row.get("Image") + ".png");
            String display = String.format(
                    "<span class='country-summary'><img src='%s' alt=''><span><strong>%s</strong><br>%s</span></span>",
                    HtmlUtils.htmlEscape(imageUrl), HtmlUtils.htmlEscape(name), HtmlUtils.htmlEscape(description));
            DataListCountries.addItem(name, value, true, false, null, null, null, false, display, null);
        }
    }
}
