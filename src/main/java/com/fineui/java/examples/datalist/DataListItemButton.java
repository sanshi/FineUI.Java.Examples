package com.fineui.java.examples.datalist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DataList;
import com.fineui.java.examples.code.DataSourceUtil;
import com.fineui.java.examples.code.PageBase;

import java.util.Map;

@FineUIPage("data-list/data-list-item-button")
public class DataListItemButton extends PageBase {
    DataList DataListCountries;

    public void Page_Load(Object sender, EventArgs e) {
        if (isPostBack()) {
            return;
        }

        for (Map<String, Object> row : DataSourceUtil.getCountryTable()) {
            String value = row.get("Id").toString();
            String name = row.get("Name").toString();
            String description = row.get("Desc").toString();
            DataListCountries.addItem(name, value, true, false, null, null, null, false,
                    null, Map.of("description", description));
        }
    }
}
