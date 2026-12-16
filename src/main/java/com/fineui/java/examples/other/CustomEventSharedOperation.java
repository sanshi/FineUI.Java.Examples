package com.fineui.java.examples.other;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.examples.code.CheckPower;
import com.fineui.java.examples.code.PageBase;

/** 自定义回发和按钮共用业务方法。 */
@FineUIPage("other/custom-event-shared-operation")
public class CustomEventSharedOperation extends PageBase {
    TextBox tbxTitle;
    Label labResult;

    // 按回车和点击按钮是两个回发入口。两个入口各自检查权限，再调用同一个普通方法。
    @CheckPower("Preview")
    public void tbxTitle_Enter(Object sender, CustomEventArgs e) {
        preview("回车");
    }

    @CheckPower("Preview")
    public void btnPreview_Click(Object sender, EventArgs e) {
        preview("按钮");
    }

    private void preview(String source) {
        String title = tbxTitle.getText().trim();
        labResult.setText(title.isEmpty() ? "请输入标题" : source + "预览：" + title);
    }
}
