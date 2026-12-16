package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.TriggerBox;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("form/trigger-box-blur")
public class TriggerBoxBlur extends PageBase {
    private TriggerBox TriggerBox1;
    private TriggerBox tbxNamed;

    public void search(Object sender, EventArgs e) {
        showSearchResult(TriggerBox1.getText());
    }

    public void tbxNamed_Search(Object sender, EventArgs e) {
        showSearchResult(tbxNamed.getText());
    }

    private void showSearchResult(String text) {
        String keyword = text.trim();
        showNotify(keyword.isEmpty() ? "取消搜索！" : "在关键词“" + keyword + "”中搜索");
    }
}
