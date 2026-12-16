package com.fineui.java.examples.form;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.Alert;
import com.fineui.java.core.TriggerClickEventArgs;
import com.fineui.java.core.controls.TriggerBox;
import com.fineui.java.examples.code.PageBase;

/** 触发按钮点击事件。 */
@FineUIPage("form/trigger-click")
public class TriggerClick extends PageBase {
    TriggerBox tbxProduct;

    public void tbxProduct_Search_Click(Object sender, TriggerClickEventArgs e) {
        Alert.show("查询：" + tbxProduct.getText());
    }

    public void tbxProduct_Details_Click(Object sender, TriggerClickEventArgs e) {
        Alert.show("详情：" + tbxProduct.getText());
    }
}
