package com.fineui.java.examples.datamodel;

import com.fineui.java.binding.BindProperty;
import com.fineui.java.binding.HiddenProperty;
import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.NumberBox;
import com.fineui.java.core.controls.TextBox;
import com.fineui.java.examples.code.PageBase;

import java.math.BigDecimal;

@FineUIPage("data-model/model-version-conflict")
public class ModelVersionConflict extends PageBase {
    private static final String VERSION_SESSION_KEY = "ModelVersionConflict.LatestVersion";

    @BindProperty
    private Input input;

    @HiddenProperty
    private int loadedVersion;

    private Label labVersions;
    private Label labResult;
    private TextBox tbxCustomerCode;
    private NumberBox nbxCreditLimit;

    public void Page_Init(Object sender, EventArgs e) {
        if (!isPostBack()) {
            loadedVersion = latestVersion();
            input = readDemoRecord();
        }
    }

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            showVersions();
        }
    }

    public Input getInput() {
        return input;
    }

    // 用服务器会话模拟数据库中的最新版本。例如页面仍持有版本 1，后台可以已更新到版本 2。
    private int latestVersion() {
        Object version = session().getAttribute(VERSION_SESSION_KEY);
        return version instanceof Integer number ? number : 1;
    }

    private static Input readDemoRecord() {
        Input record = new Input();
        record.setCustomerCode("C002");
        record.setCreditLimit(BigDecimal.valueOf(80000));
        return record;
    }

    private void showVersions() {
        labVersions.setText("打开时的版本：" + loadedVersion + "，服务器版本：" + latestVersion());
    }

    public void btnSimulateUpdate_Click(Object sender, EventArgs e) {
        getModelState().clear();
        session().setAttribute(VERSION_SESSION_KEY, latestVersion() + 1);
        showVersions();
        labResult.setText("服务器版本已更新，当前输入仍保留。");
    }

    public void btnSubmit_Click(Object sender, EventArgs e) {
        if (loadedVersion != latestVersion()) {
            // 版本过期影响整条记录，登记全局错误，让用户重新加载资料后再提交。
            getModelState().addGlobalError("客户资料已被其他用户更新，请重新加载后再提交。");
        }

        if (!getModelState().isValid()) {
            return;
        }
        labResult.setText("版本检查通过，本页未写入数据库。");
    }

    public void btnReloadRecord_Click(Object sender, EventArgs e) {
        getModelState().clear();
        loadedVersion = latestVersion();
        input = readDemoRecord();
        tbxCustomerCode.setValue(input.getCustomerCode());
        nbxCreditLimit.setValue(input.getCreditLimit().toPlainString());
        showVersions();
        labResult.setText("已重新加载客户资料。");
    }

    public static class Input {
        private String customerCode;
        private BigDecimal creditLimit;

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
    }
}
