package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.ListItem;
import com.fineui.java.examples.code.ProvinceCityCountyData;
import com.fineui.java.examples.code.PageBase;

import java.util.List;

/**
 * 中国省市县联动（路由 {@code drop-down-list/sheng-shi-xian}）：三个下拉列表级联——选省份加载地区市、选地区市加载县区市；
 * 无需在后台维持列表项状态，选中项改变时经回发重新绑定下级列表。
 */
@FineUIPage("drop-down-list/sheng-shi-xian")
public class ShengShiXian extends PageBase {

    protected DropDownList ddlSheng;
    protected DropDownList ddlShi;
    protected DropDownList ddlXian;
    protected Label labResult;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            bindSheng();
            bindShi();
            bindXian();
        }
    }

    private void bindSheng() {
        ProvinceCityCountyData.bind(ddlSheng, ProvinceCityCountyData.provinces());

        ddlSheng.getItems().insert(0, new ListItem("选择省份", "-1"));
        ddlSheng.setSelectedValue("-1");
    }

    private void bindShi() {
        String sheng = ddlSheng.getSelectedValue();

        if (sheng != null && !sheng.isEmpty() && !"-1".equals(sheng)) {
            var cities = ProvinceCityCountyData.cities(sheng);
            if (cities != null) {
                ProvinceCityCountyData.bind(ddlShi, cities);
            }
        }

        ddlShi.getItems().insert(0, new ListItem("选择地区市", "-1"));
        ddlShi.setSelectedValue("-1");

        // 是否禁用
        ddlShi.setEnabled(ddlShi.getItems().getCount() != 1);
    }

    private void bindXian() {
        String shi = ddlShi.getSelectedValue();

        if (shi != null && !shi.isEmpty() && !"-1".equals(shi)) {
            var counties = ProvinceCityCountyData.counties(shi);
            if (counties != null) {
                ProvinceCityCountyData.bind(ddlXian, counties);
            }
        }

        ddlXian.getItems().insert(0, new ListItem("选择县级市", "-1"));
        ddlXian.setSelectedValue("-1");

        // 是否禁用
        ddlXian.setEnabled(ddlXian.getItems().getCount() != 1);
    }

    public void ddlSheng_SelectedIndexChanged(Object sender, EventArgs e) {
        ddlShi.getItems().clear();
        bindShi();

        ddlXian.getItems().clear();
        bindXian();
    }

    public void ddlShi_SelectedIndexChanged(Object sender, EventArgs e) {
        ddlXian.getItems().clear();
        bindXian();
    }

    public void btnSubmit_Click(Object sender, EventArgs e) {
        String xian = ddlXian.getSelectedValue();
        labResult.setText("您选择的省市县：" + ProvinceCityCountyData.provinceName(ddlSheng.getSelectedValue()) + " | "
                + ProvinceCityCountyData.cityName(ddlShi.getSelectedValue())
                + ("-1".equals(xian) ? "" : " | " + ProvinceCityCountyData.countyName(xian)));
    }
}
