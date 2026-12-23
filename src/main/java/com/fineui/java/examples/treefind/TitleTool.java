package com.fineui.java.examples.treefind;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.enums.ClientModule;
import com.fineui.java.examples.code.PageBase;

@FineUIPage("tree-find/title-tool")
public class TitleTool extends PageBase {
    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            // 标题栏工具通过脚本打开浮动条，页面不需要常驻查找框。
            getPageManager().requireModules(ClientModule.TreeFind);
        }
    }
}
