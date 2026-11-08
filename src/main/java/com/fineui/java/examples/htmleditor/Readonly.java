package com.fineui.java.examples.htmleditor;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.HtmlEditor;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.examples.code.PageBase;

/** 只读与恢复编辑：展示内置编辑器与普通后台事件的配合。 */
@FineUIPage("html-editor/readonly")
public class Readonly extends PageBase {
    protected HtmlEditor HtmlEditor1;
    protected TextArea TextArea1;

    public void Button1_Click(Object sender, EventArgs e) {
        TextArea1.setValue(HtmlEditor1.getText());
    }

    public void Button2_Click(Object sender, EventArgs e) {
        HtmlEditor1.setText(TextArea1.getValue());
    }
}
