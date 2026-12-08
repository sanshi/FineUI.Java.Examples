package com.fineui.java.examples.gridexport;

import com.fineui.java.binding.Display;
import com.fineui.java.binding.DisplayFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** 导出示例的一行订单。表格和工作簿都从属性标注读取标题，例如 orderNo 的显示名是“订单编号”。 */
public final class DemoOrder {
    static final int PICTURE_GROUP = 1;

    private final int id;
    private final String orderNo;
    private final String customerName;
    private final String phone;
    private final BigDecimal amount;
    private final LocalDateTime createdAt;
    private final boolean approved;

    DemoOrder(int id, String orderNo, String customerName, String phone,
              BigDecimal amount, LocalDateTime createdAt, boolean approved) {
        this.id = id;
        this.orderNo = orderNo;
        this.customerName = customerName;
        this.phone = phone;
        this.amount = amount;
        this.createdAt = createdAt;
        this.approved = approved;
    }

    public int getId() {
        return id;
    }

    @Display(name = "订单编号")
    public String getOrderNo() {
        return orderNo;
    }

    @Display(name = "客户名称")
    public String getCustomerName() {
        return customerName;
    }

    @Display(name = "联系电话")
    public String getPhone() {
        return phone;
    }

    @Display(name = "订单金额")
    public BigDecimal getAmount() {
        return amount;
    }

    @Display(name = "下单日期")
    @DisplayFormat(pattern = "yyyy-MM-dd")
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Display(name = "状态")
    public String getStatus() {
        return approved ? "已完成" : "待审批";
    }

    @Display(name = "已审核")
    public boolean getApproved() {
        return approved;
    }

    @Display(name = "审核标记")
    public String getApprovalText() {
        return approved ? "√" : "×";
    }

    @Display(name = "语文")
    public int getChinese() {
        return 91;
    }

    @Display(name = "数学")
    public int getMath() {
        return 89;
    }

    @Display(name = "总分")
    public int getTotal() {
        return getChinese() + getMath();
    }

    @Display(name = "分组图片")
    public int getPicture() {
        return PICTURE_GROUP;
    }
}
