package com.fineui.java.examples.treemove;

import com.fineui.java.core.FineUIPage;
import com.fineui.java.examples.code.PageBase;
import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.PageContext;
import com.fineui.java.core.controls.Tree;
import com.fineui.java.examples.code.TreeDemoState;
import com.fineui.java.examples.code.Json;


@FineUIPage("tree-move/save-node-order")
public class SaveNodeOrder extends PageBase {
    Tree Tree1;
    private static final String KEY = "TreeMoveChanges";

    private TreeDemoState current() {
        Object stored = session().getAttribute(KEY);
        return stored instanceof TreeDemoState state ? state : TreeDemoState.initial(true);
    }

    public String getSavedStateJson() {
        return Json.encodeForScriptData(current().snapshot());
    }

    public void Page_CustomEvent(Object sender, CustomEventArgs e) {
        if (!"SaveTreeChanges".equals(e.getEventName())) {
            return;
        }
        int version = Json.parse(e.getArgument()).path("version").asInt(-1);
        synchronized (session()) {
            var updated = current().apply(Tree1.getModifiedData(), version, true);
            if (updated != null) {
                session().setAttribute(KEY, updated);
            }
            PageContext.invokeFunction("completeTreeSave", updated == null ? -1 : updated.version());
        }
    }
}
