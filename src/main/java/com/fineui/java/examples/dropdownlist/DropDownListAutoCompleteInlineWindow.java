package com.fineui.java.examples.dropdownlist;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.examples.code.PageBase;

/** 窗体内自动完成示例。 */
@FineUIPage("drop-down-list/auto-complete-inline-window")
public class DropDownListAutoCompleteInlineWindow extends PageBase {

    protected DropDownList ddlLanguage;

    public void Page_Load(Object sender, EventArgs e) {
    }

    public void Button1_Click(Object sender, EventArgs e) {
        showNotify("用户输入值：" + ddlLanguage.getText());
    }
}
