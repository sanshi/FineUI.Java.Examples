package com.fineui.java.examples.iframe.window;

import com.fineui.java.core.ActiveWindow;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.SimpleForm;
import com.fineui.java.examples.code.PageBase;

/**
 * 子页：表单改变确认（路由 {@code iframe/window/iframe-window}）。启用了表单改变确认
 * （{@code getPageManager().enableFormChangeConfirm(true)}）：编辑表单后再关闭窗体/选项卡/浏览器
 * 会弹出「确认放弃修改」保护（底层 {@code $(window).on('beforeunload')}）。
 * 「保存数据」按钮经 {@code ActiveWindow.hide()} 隐藏窗体。
 */
@FineUIPage("iframe/window/iframe-window")
public class IFrameWindow extends PageBase {

    SimpleForm SimpleForm1;

    public void Page_Init(Object sender, EventArgs e) {
        getPageManager().enableFormChangeConfirm(true);
    }

    public void btnClosePostBack_Click(Object sender, EventArgs e) {
        // 提交后先清除表单的修改标记，避免关闭窗体时再次询问是否放弃刚提交的内容。
        SimpleForm1.clearDirty();
        ActiveWindow.hide();
    }
}
