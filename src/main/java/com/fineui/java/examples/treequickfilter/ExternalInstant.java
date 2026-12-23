package com.fineui.java.examples.treequickfilter;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.enums.ClientModule;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("tree-quick-filter/external-instant")
public class ExternalInstant extends PageBase {

    public void Page_Load(Object sender, EventArgs e) {
        // 树内没有过滤框，先为外部输入框调用 setQuickFilterText() 准备过滤脚本。
        if (!isPostBack()) {
            getPageManager().requireModules(ClientModule.TreeQuickFilter);
        }
    }
}
