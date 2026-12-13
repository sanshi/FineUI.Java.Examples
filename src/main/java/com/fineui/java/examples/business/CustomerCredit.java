package com.fineui.java.examples.business;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Button;
import com.fineui.java.core.controls.CheckBox;
import com.fineui.java.core.controls.DropDownList;
import com.fineui.java.core.controls.HiddenField;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.core.controls.RadioButtonList;
import com.fineui.java.core.controls.TextArea;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.core.controls.ToolbarText;
import com.fineui.java.examples.business.BusinessData.Customer;
import com.fineui.java.examples.code.PageBase;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@FineUIPage("business/customer-credit")
public class CustomerCredit extends PageBase {
    private DropDownList CustomerPicker;
    private ToolbarText Account;
    private ToolbarText ProgressText;
    private ToolbarText Feedback;
    private Button SaveProfile;
    private Button Withdraw;
    private Button SubmitCredit;
    private HiddenField ProfileVersion;
    private Label FullName;
    private TextBox CustomerCode;
    private TextBox ContactName;
    private TextBox Mobile;
    private TextBox Address;
    private Label InvoiceName;
    private CheckBox SameAddress;
    private TextBox Billing;
    private Label CurrentLimit;
    private Label Used;
    private Label Available;
    private NumberBox Requested;
    private Label RangeHint;
    private RadioButtonList Term;
    private TextArea Reason;
    private CheckBox Confirmed;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            CustomerPicker.setDataSource(BusinessData.customers(session()).stream()
                    .map(c -> Map.of("Id", String.valueOf(c.id()), "Name", c.name() + "有限公司")).toList());
            CustomerPicker.dataBind();
            loadCustomer("");
        }
    }

    private static String money(int value) {
        return String.format(Locale.ROOT, "¥ %,d", value);
    }

    private void clearErrors() {
        CustomerCode.clearInvalid();
        ContactName.clearInvalid();
        Mobile.clearInvalid();
        Address.clearInvalid();
        Billing.clearInvalid();
        Requested.clearInvalid();
        Term.clearInvalid();
        Reason.clearInvalid();
        Confirmed.clearInvalid();
    }

    private void loadCustomer(String feedback) {
        List<Customer> customers = BusinessData.customers(session());
        Customer customer = customers.stream().filter(c -> String.valueOf(c.id()).equals(CustomerPicker.getSelectedValue()))
                .findFirst().orElse(customers.get(0));
        CustomerPicker.setSelectedValue(String.valueOf(customer.id()));
        ProfileVersion.setText(customer.id() + "/" + customer.revision());
        Account.setText(customer.tier() + "　客户经理 " + customer.owner());
        FullName.setText(customer.name() + "有限公司");
        InvoiceName.setText(customer.name() + "有限公司");
        CustomerCode.setValue(customer.code());
        ContactName.setValue(customer.contact());
        Mobile.setValue(customer.phone());
        Address.setValue(customer.address());
        SameAddress.setChecked(customer.sameAddress());
        Billing.setValue(customer.billing());
        Billing.setEnabled(!customer.sameAddress() && !customer.pending());
        CurrentLimit.setText(money(customer.limit()));
        Used.setText(money(customer.used()) + String.format(Locale.ROOT, "　占 %.1f%%", customer.used() * 100.0 / customer.limit()));
        Available.setText(money(customer.limit() - customer.used()));
        RangeHint.setText(money(customer.used()) + " 至 " + money(customer.ceiling()));
        Requested.setValue(String.valueOf(customer.requested()));
        Term.setSelectedValue(customer.term());
        Reason.setValue(customer.reason());
        Confirmed.setChecked(customer.pending());
        Requested.setEnabled(!customer.pending());
        Term.setEnabled(!customer.pending());
        Reason.setEnabled(!customer.pending());
        Confirmed.setEnabled(!customer.pending());
        // 申请沿用同一份客户档案。审批期间冻结已确认资料，撤回后再修改。
        CustomerCode.setEnabled(!customer.pending());
        ContactName.setEnabled(!customer.pending());
        Mobile.setEnabled(!customer.pending());
        Address.setEnabled(!customer.pending());
        SameAddress.setEnabled(!customer.pending());
        SaveProfile.setEnabled(!customer.pending());
        Withdraw.setHidden(!customer.pending());
        SubmitCredit.setHidden(customer.pending());
        ProgressText.setText(customer.pending() ? "待审批 · " + money(customer.requested()) : "未提交");
        Feedback.setText(feedback);
        if (isPostBack()) {
            clearErrors();
        }
    }

    private Customer currentCustomer() {
        Customer customer = BusinessData.customers(session()).stream()
                .filter(c -> String.valueOf(c.id()).equals(CustomerPicker.getSelectedValue())).findFirst().orElse(null);
        // 另一个窗口可能已提交申请，旧页面不能直接覆盖新记录。
        if (customer == null || !(customer.id() + "/" + customer.revision()).equals(ProfileVersion.getText())) {
            loadCustomer("资料已更新，请重新核对。");
            return null;
        }
        return customer;
    }

    private boolean validateProfile(Customer customer) {
        String code = CustomerCode.getValue().trim().toUpperCase(Locale.ROOT);
        boolean valid = true;
        if (!code.matches("[A-Z][A-Z0-9]{2,11}")) {
            CustomerCode.markInvalid("请输入 3 至 12 位字母或数字，以字母开头。");
            valid = false;
        } else if (BusinessData.customers(session()).stream().anyMatch(c -> c.id() != customer.id() && c.code().equals(code))) {
            CustomerCode.markInvalid("该客户编号已被使用。");
            valid = false;
        }
        String name = ContactName.getValue().trim();
        if (name.isEmpty() || name.length() > 24) {
            ContactName.markInvalid("请输入联系人姓名，最多 24 字。");
            valid = false;
        }
        if (!Mobile.getValue().trim().matches("1[3-9][0-9]{9}")) {
            Mobile.markInvalid("请输入 11 位手机号码。");
            valid = false;
        }
        int addressLength = Address.getValue().trim().length();
        if (addressLength < 5 || addressLength > 100) {
            Address.markInvalid("请填写完整注册地址，长度为 5 至 100 字。");
            valid = false;
        }
        int billingLength = Billing.getValue().trim().length();
        if (!SameAddress.isChecked() && (billingLength < 5 || billingLength > 100)) {
            Billing.markInvalid("请填写完整开票地址，长度为 5 至 100 字。");
            valid = false;
        }
        return valid;
    }

    private boolean validateApplication(Customer customer, int amount) {
        boolean valid = true;
        if (amount < customer.used() || amount > customer.ceiling()) {
            Requested.markInvalid("申请总额须在 " + money(customer.used()) + " 至 " + money(customer.ceiling()) + " 之间。");
            valid = false;
        }
        String term = Term.getSelectedValue();
        if (!"30".equals(term) && !"60".equals(term) && !("90".equals(term) && "战略客户".equals(customer.tier()))) {
            Term.markInvalid("标准客户可选 30 天或 60 天，战略客户还可选 90 天。");
            valid = false;
        }
        int length = Reason.getValue().trim().length();
        if (length < 5 || length > 160) {
            Reason.markInvalid("请用 5 至 160 字说明申请理由。");
            valid = false;
        }
        if (!Confirmed.isChecked()) {
            Confirmed.markInvalid("请确认资料与金额。");
            valid = false;
        }
        return valid;
    }

    private void saveChanges(boolean submit) {
        Customer current = currentCustomer();
        if (current == null || current.pending()) {
            return;
        }
        clearErrors();
        boolean valid = validateProfile(current);
        String rawAmount = Requested.getValue();
        int amount = rawAmount.matches("[0-9]{1,8}") ? Integer.parseInt(rawAmount) : 0;
        // 一次显示两组错误，避免客户先修完资料才看到授信问题。
        if (submit && !validateApplication(current, amount)) {
            valid = false;
        }
        if (!valid) {
            Feedback.setText("请修正标出的字段。");
            return;
        }

        String address = Address.getValue().trim();
        Customer saved = new Customer(current.id(), current.name(), CustomerCode.getValue().trim().toUpperCase(Locale.ROOT),
                ContactName.getValue().trim(), Mobile.getValue().trim(), address, SameAddress.isChecked(),
                SameAddress.isChecked() ? address : Billing.getValue().trim(), current.ownerId(), current.owner(), current.limit(), current.used(),
                submit ? amount : current.requested(), submit ? Term.getSelectedValue() : current.term(),
                submit ? Reason.getValue().trim() : current.reason(), submit || current.pending(), current.revision() + 1);
        BusinessData.save(session(), saved);
        if (submit) {
            loadCustomer("已提交，当前额度不变。");
            return;
        }

        // 单独保存资料时保留右侧尚未提交的申请草稿。
        ProfileVersion.setText(saved.id() + "/" + saved.revision());
        CustomerCode.setValue(saved.code());
        Billing.setValue(saved.billing());
        Feedback.setText("客户资料已保存。");
    }

    public void CustomerPicker_Changed(Object sender, EventArgs e) {
        loadCustomer("");
    }

    public void Restore_Click(Object sender, EventArgs e) {
        loadCustomer("已恢复上次保存的资料。");
    }

    public void SameAddress_Changed(Object sender, EventArgs e) {
        Billing.setEnabled(!SameAddress.isChecked());
        Billing.clearInvalid();
        if (SameAddress.isChecked()) {
            Billing.setValue(Address.getValue());
        }
    }

    public void SaveProfile_Click(Object sender, EventArgs e) {
        saveChanges(false);
    }

    public void SubmitCredit_Click(Object sender, EventArgs e) {
        saveChanges(true);
    }

    public void Withdraw_Click(Object sender, EventArgs e) {
        Customer customer = currentCustomer();
        if (customer == null || !customer.pending()) {
            return;
        }
        Customer withdrawn = new Customer(customer.id(), customer.name(), customer.code(), customer.contact(),
                customer.phone(), customer.address(), customer.sameAddress(), customer.billing(), customer.ownerId(), customer.owner(),
                customer.limit(), customer.used(), customer.requested(), customer.term(), customer.reason(), false,
                customer.revision() + 1);
        BusinessData.save(session(), withdrawn);
        loadCustomer("申请已撤回，可修改后再次提交。");
    }
}
