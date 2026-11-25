package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.RadioButtonList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("form/radio-button-list-item-renderer")
public class RadioButtonListItemRenderer extends PageBase {
    protected RadioButtonList rblDelivery;
    protected Label labResult;

    public void btnReadSelection_Click(Object sender, EventArgs e) {
        String value = rblDelivery.getSelectedValue();
        labResult.setText("选中值：" + (value == null || value.isEmpty() ? "无" : value));
    }
}
