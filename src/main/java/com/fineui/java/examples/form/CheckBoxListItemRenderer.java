package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.CheckBoxList;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("form/check-box-list-item-renderer")
public class CheckBoxListItemRenderer extends PageBase {
    protected CheckBoxList cblPackages;
    protected Label labResult;

    public void btnReadSelection_Click(Object sender, EventArgs e) {
        String value = String.join(", ", cblPackages.getSelectedValueArray());
        labResult.setText("选中值：" + (value.isEmpty() ? "无" : value));
    }
}
