package com.fineui.java.examples.gridrowpinning;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.examples.code.PageBase;

import java.util.List;
import java.util.Map;

@FineUIPage("grid-row-pinning/pin-selected-rows")
public class PinSelectedRows extends PageBase {
    Grid Grid1;

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            Grid1.setDataSource(quotations());
            Grid1.dataBind();
        }
    }

    /** 同一规格和采购数量下的含税报价。固定报价时使用唯一报价单号，保留供应商和交期的对应关系。 */
    private static List<Map<String, Object>> quotations() {
        return List.of(
            quote("Q-001", "华东轴承", 12.80, 7, "月结 30 天", "在供基准"),
            quote("Q-002", "海宁精工", 12.45, 10, "月结 30 天", "备选报价"),
            quote("Q-003", "南通机电", 13.10, 3, "货到付款", "现货速交"),
            quote("Q-004", "湖州轴业", 12.60, 8, "月结 30 天", "常规报价"),
            quote("Q-005", "苏州精密", 12.72, 6, "月结 45 天", "常规报价"),
            quote("Q-006", "宁波传动", 12.38, 12, "货到付款", "常规报价"),
            quote("Q-007", "昆山机电", 12.92, 5, "月结 30 天", "常规报价"),
            quote("Q-008", "常州轴承", 12.56, 9, "月结 30 天", "常规报价"),
            quote("Q-009", "嘉兴传动", 12.88, 4, "月结 30 天", "常规报价"),
            quote("Q-010", "绍兴机械", 12.49, 11, "月结 45 天", "常规报价"),
            quote("Q-011", "无锡轴业", 12.70, 7, "月结 30 天", "常规报价"),
            quote("Q-012", "台州精工", 12.36, 14, "货到付款", "常规报价"),
            quote("Q-013", "金华轴承", 12.82, 6, "月结 45 天", "常规报价"),
            quote("Q-014", "上海传动", 13.18, 2, "货到付款", "现货速交"),
            quote("Q-015", "杭州精密", 12.54, 8, "月结 30 天", "常规报价"),
            quote("Q-016", "温州机电", 12.65, 7, "月结 30 天", "常规报价"));
    }

    private static Map<String, Object> quote(String id, String supplier, double unitPrice, int leadDays,
                                              String terms, String remark) {
        return Map.of("QuoteNo", id, "Supplier", supplier, "UnitPrice", unitPrice,
                      "LeadDays", leadDays, "Terms", terms, "Remark", remark);
    }
}
