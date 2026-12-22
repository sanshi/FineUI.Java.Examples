package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.RadioItemEventArgs;
import com.fineui.java.core.RawHtml;
import com.fineui.java.core.controls.RadioItem;
import com.fineui.java.examples.code.PageBase;

import java.util.ArrayList;
import java.util.List;

/**
 * 单选按钮列表 - 图标项（可信 HTML）演示页（路由 {@code form/radio-button-list-image-item}）：列表项文本为「图标 + 名称」
 * 的 HTML 片段，以列表项 {@code textRaw} 信任标记原样输出、不转义。
 *
 * <p>三个列表演示同一效果的三种等价数据供给方式：① 数据绑定 + {@code DataTextRaw}（整列文本按可信 HTML 输出）；
 * ② {@code OnItemDataBound}（逐项事件回调里 {@code setTextRawHtml}）；③ 构造 {@code RadioItem} 后通过 {@code getItems().add(item)} 加入列表。
 * 三组共用固定国家代码和名称生成图标。
 */
@FineUIPage("form/radio-button-list-image-item")
public class RadioButtonListImageItem extends PageBase {

    com.fineui.java.core.controls.RadioButtonList RadioButtonList1;
    com.fineui.java.core.controls.RadioButtonList RadioButtonList2;
    com.fineui.java.core.controls.RadioButtonList RadioButtonList3;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            loadDataBind();
            loadItemDataBound();
            loadManualItems();
        }
    }

    // 示例用国家数据（Code 为国家代码，对应 /res/icon/flag_{code}.png；Name 为显示名称）
    private List<Country> getCountries() {
        return new ArrayList<>(List.of(
                new Country("cn", "中国"),
                new Country("us", "美国"),
                new Country("ru", "俄罗斯"),
                new Country("de", "德国")
        ));
    }

    // ① DataBind + DataTextRaw（自动绑定：整列文本按可信 HTML 输出）
    private void loadDataBind() {
        List<Country> list = new ArrayList<>();
        for (Country c : getCountries()) {
            c.setDisplay(flagHtml(c).getValue());
            list.add(c);
        }

        RadioButtonList1.setDataValueField("code");
        RadioButtonList1.setDataTextField("display");
        RadioButtonList1.setDataTextRaw(true);      // 整列文本作为可信 HTML 原样输出（不转义）
        RadioButtonList1.setDataSource(list);
        RadioButtonList1.dataBind();

        RadioButtonList1.setSelectedValue("cn");
    }

    // ② 绑定时逐项指定国旗图标。
    private void loadItemDataBound() {
        RadioButtonList2.setDataValueField("code");
        RadioButtonList2.setDataTextField("name");
        RadioButtonList2.setDataSource(getCountries());
        RadioButtonList2.dataBind();

        RadioButtonList2.setSelectedValue("us");
    }

    public void RadioButtonList2_ItemDataBound(Object sender, RadioItemEventArgs e) {
        Country country = (Country) e.getDataItem();
        e.getItem().setTextRawHtml(flagHtml(country));
    }

    // ③ 直接构造列表项。提交国家代码，显示国旗和名称。
    private void loadManualItems() {
        for (Country country : getCountries()) {
            RadioItem item = new RadioItem();
            item.setValue(country.getCode());
            item.setTextRawHtml(flagHtml(country));
            RadioButtonList3.getItems().add(item);
        }
        RadioButtonList3.setSelectedValue("ru");
    }

    private static RawHtml flagHtml(Country country) {
        // 代码和名称取自本页固定名单。换成外部数据时应先校验图标路径并编码名称。
        return new RawHtml("<img src=\"/res/icon/flag_%s.png\" style=\"vertical-align:middle;\" />&nbsp;%s",
                country.getCode(), country.getName());
    }

    public void btnSubmit_Click(Object sender, EventArgs e) {
        showNotify("① " + s(RadioButtonList1.getSelectedValue())
                + "　② " + s(RadioButtonList2.getSelectedValue())
                + "　③ " + s(RadioButtonList3.getSelectedValue()));
    }

    private static String s(String v) {
        return v == null ? "" : v;
    }

    /** 演示数据类：Code 为值字段、Name 为文本字段、Display 为预拼好的可信 HTML 文本字段。 */
    public static class Country {
        private final String code;
        private final String name;
        private String display;

        public Country(String code, String name) {
            this.code = code;
            this.name = name;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

        public String getDisplay() {
            return display;
        }

        public void setDisplay(String display) {
            this.display = display;
        }
    }
}
