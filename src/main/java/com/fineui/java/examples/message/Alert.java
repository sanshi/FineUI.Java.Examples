package com.fineui.java.examples.message;

import com.fineui.java.core.CustomEventArgs;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.MessageBoxKind;
import com.fineui.java.core.controls.CheckBox;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.core.controls.RadioButtonList;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.core.enums.Target;
import com.fineui.java.examples.code.PageBase;

/**
 * 提示对话框演示页（路由 {@code message/alert}）：表单里配置「消息提示 / 标题 / 消息类别 / 是否可关闭 /
 * 对话框 ID / 宽高限制 / 弹出位置」等属性，点击按钮回发后由服务端弹出 {@code F.alert} 消息框。
 */
@FineUIPage("message/alert")
public class Alert extends PageBase {

    protected TextBox tbxMessage;
    protected TextBox tbxTitle;
    protected CheckBox cbxEnableClose;
    protected RadioButtonList rblMessageBoxKind;
    protected TextBox tbxID;
    protected NumberBox nbWidth;
    protected NumberBox nbMinWidth;
    protected NumberBox nbMaxWidth;
    protected RadioButtonList rblTarget;

    public void Page_Load(Object sender, EventArgs e) {
    }

    public void btnSubmit_Click(Object sender, EventArgs e) {
        MessageBoxKind kind = messageBoxKind(rblMessageBoxKind.getSelectedValue());
        Target target = target(rblTarget.getSelectedValue());

        String id = tbxID.getText();
        boolean enableClose = cbxEnableClose.isChecked();
        Integer width = intOrNull(nbWidth.getText());
        Integer minWidth = intOrNull(nbMinWidth.getText());
        Integer maxWidth = intOrNull(nbMaxWidth.getText());

        com.fineui.java.core.Alert alert = new com.fineui.java.core.Alert();
        alert.setMessage(tbxMessage.getText());
        alert.setTitle(tbxTitle.getText());
        alert.setMessageBoxKind(kind);
        alert.setTarget(target);
        alert.setId(id);
        alert.setEnableClose(enableClose);
        alert.setWidth(width);
        alert.setMinWidth(minWidth);
        alert.setMaxWidth(maxWidth);
        alert.show();
    }

    public void btnCallback_Click(Object sender, EventArgs e) {
        com.fineui.java.core.Alert alert = new com.fineui.java.core.Alert();
        alert.setMessage("保存完成，点确定后通知服务端。");
        alert.setTitle("具名回调");
        alert.setMessageBoxKind(MessageBoxKind.Success);
        alert.setOkFunction("onAlertAcknowledged");
        alert.show();
    }

    public void Page_CustomEvent(Object sender, CustomEventArgs e) {
        if ("AlertAcknowledged".equals(e.getEventName())) {
            showNotify("消息框确定回调已执行");
        }
    }

    /** 单选值（如 "Warning"）→ 消息类别。无法识别时使用 None，不显示内置图标或类别配色。 */
    private static MessageBoxKind messageBoxKind(String name) {
        if (name == null) {
            return MessageBoxKind.None;
        }
        for (MessageBoxKind kind : MessageBoxKind.values()) {
            if (kind.name().equalsIgnoreCase(name)) {
                return kind;
            }
        }
        return MessageBoxKind.None;
    }

    /** 单选值（如 "Top"）→ 弹出位置枚举；无法识别回落当前页面。 */
    private static Target target(String name) {
        if (name == null) {
            return Target.Self;
        }
        for (Target target : Target.values()) {
            if (target.name().equalsIgnoreCase(name)) {
                return target;
            }
        }
        return Target.Self;
    }

    /** 数字输入框文本 → Integer；空/非法返回 null（不设置该属性）。 */
    private static Integer intOrNull(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(text);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
