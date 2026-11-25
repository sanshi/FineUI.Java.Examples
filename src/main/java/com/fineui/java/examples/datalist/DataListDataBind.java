package com.fineui.java.examples.datalist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Button;
import com.fineui.java.core.controls.DataList;
import com.fineui.java.core.controls.HiddenField;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@FineUIPage("data-list/data-list-data-bind")
public class DataListDataBind extends PageBase {
    DataList DataList1;
    Button btnAppend;
    HiddenField hfLoadedCount;
    Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            loadCities(false);
        }
    }

    private void loadCities(boolean reverse) {
        List<Map<String, String>> cities = new ArrayList<>(List.of(
                Map.of("Id", "beijing", "Name", "北京"),
                Map.of("Id", "shanghai", "Name", "上海"),
                Map.of("Id", "guangzhou", "Name", "广州")));
        if (reverse) {
            Collections.reverse(cities);
        }
        DataList1.setDataSource(cities);
        DataList1.dataBind();
    }

    public void btnReload_Click(Object sender, EventArgs e) {
        loadCities(true);
        hfLoadedCount.setText("0");
        btnAppend.setText("加载更多");
        btnAppend.setEnabled(true);
        labResult.setText("数据数量：3");
    }

    public void btnAppend_Click(Object sender, EventArgs e) {
        List<Map<String, Object>> remainingCities = List.of(
                Map.of("text", "深圳", "value", "shenzhen"),
                Map.of("text", "杭州", "value", "hangzhou"),
                Map.of("text", "南京", "value", "nanjing"));
        int loadedCount;
        try {
            loadedCount = Integer.parseInt(hfLoadedCount.getText());
        } catch (NumberFormatException ex) {
            return;
        }
        if (loadedCount < 0 || loadedCount >= remainingCities.size()) {
            return;
        }

        // 最后一批可能不足两个城市，只追加尚未显示的部分。
        int end = Math.min(loadedCount + 2, remainingCities.size());
        DataList1.appendData(remainingCities.subList(loadedCount, end));
        hfLoadedCount.setText(String.valueOf(end));
        labResult.setText("数据数量：" + (3 + end));
        if (end == remainingCities.size()) {
            btnAppend.setText("全部加载完毕");
            btnAppend.setEnabled(false);
        }
    }
}
