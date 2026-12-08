package com.fineui.java.examples.datamodel;

import com.fineui.java.binding.BindProperty;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.CheckBox;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.examples.code.PageBase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@FineUIPage("data-model/model-field-errors")
public class ModelFieldErrors extends PageBase {
    @BindProperty
    private Input input;

    private TextBox tbxCustomerCode;
    private NumberBox nbxCreditLimit;
    private CheckBox cbxConfirmed;
    private Label labResult;

    public void Page_Init(Object sender, EventArgs e) {
        if (!isPostBack()) {
            input = new Input();
            input.setCustomerCode("C001");
            input.setCreditLimit(BigDecimal.valueOf(120000));
        }
    }

    public Input getInput() {
        return input;
    }

    public void btnApplyModelErrors_Click(Object sender, EventArgs e) {
        // 每轮先清除本表单的旧提示。比如额度改为 80000 后，即使浏览器未做本地验证，旧额度错误也会消失。
        // 本次仍有错误的字段由模型验证在回发结束时重新标记。
        tbxCustomerCode.clearInvalid();
        nbxCreditLimit.clearInvalid();
        cbxConfirmed.clearInvalid();

        // 每条规则对应一个可修改字段。例如未确认资料时，把提示显示在确认复选框下方。
        if ("C001".equalsIgnoreCase(input.getCustomerCode())) {
            getModelState().addFieldError("input.customerCode", "客户编号已存在。");
        }
        BigDecimal creditLimit = input.getCreditLimit();
        if (creditLimit != null && creditLimit.compareTo(BigDecimal.valueOf(100000)) > 0) {
            getModelState().addFieldError("input.creditLimit", "本客户授信额度不能超过 100000。");
        }
        if (!input.isConfirmed()) {
            getModelState().addFieldError("input.confirmed", "请确认客户资料。");
        }

        if (!getModelState().isValid()) {
            labResult.setText("验证未通过，请根据错误提示修改输入。");
            return;
        }
        labResult.setText("验证通过，本页未写入数据库。");
    }

    public static class Input {
        @NotBlank(message = "请输入客户编号。")
        private String customerCode;

        @NotNull(message = "请输入授信额度。")
        private BigDecimal creditLimit;

        private boolean confirmed;

        public String getCustomerCode() {
            return customerCode;
        }

        public void setCustomerCode(String customerCode) {
            this.customerCode = customerCode;
        }

        public BigDecimal getCreditLimit() {
            return creditLimit;
        }

        public void setCreditLimit(BigDecimal creditLimit) {
            this.creditLimit = creditLimit;
        }

        public boolean isConfirmed() {
            return confirmed;
        }

        public void setConfirmed(boolean confirmed) {
            this.confirmed = confirmed;
        }
    }
}
