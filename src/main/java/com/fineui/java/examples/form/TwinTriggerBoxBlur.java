package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.TwinTriggerBox;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("form/twin-trigger-box-blur")
public class TwinTriggerBoxBlur extends PageBase {
    private TwinTriggerBox TwinTriggerBox1;

    public void search(Object sender, EventArgs e) {
        String keyword = TwinTriggerBox1.getText().trim();
        // 删除全部文字后失焦也会执行第二个按钮，此时应取消上次搜索。
        if (keyword.isEmpty()) {
            cancelSearch(sender, e);
            return;
        }

        TwinTriggerBox1.setShowTrigger1(true);
        showNotify("在关键词“" + keyword + "”中搜索");
    }

    public void cancelSearch(Object sender, EventArgs e) {
        TwinTriggerBox1.setText("");
        TwinTriggerBox1.setShowTrigger1(false);
        showNotify("取消搜索！");
    }
}
