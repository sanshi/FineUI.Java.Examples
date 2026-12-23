package com.fineui.java.examples.gridfind;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.GridPageEventArgs;
import com.fineui.java.core.controls.Grid;
import com.fineui.java.core.controls.TriggerBox;
import com.fineui.java.core.controls.HiddenField;
import com.fineui.java.core.enums.ClientModule;
import com.fineui.java.examples.code.PageBase;
import java.util.List;
import java.util.Map;

@FineUIPage("grid-find/page-items")
public class PageItems extends PageBase {
    Grid Grid1;
    TriggerBox tbxYear;
    HiddenField hfYear;

    private static final List<Map<String, String>> STUDENTS = List.of(
        Map.of("Id", "R1", "Name", "张萍萍", "EntranceYear", "2000", "Major", "材料科学与工程系", "ClassName", "材料一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R2", "Name", "陈飞", "EntranceYear", "2000", "Major", "化学系", "ClassName", "理科一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R5", "Name", "康颖颖", "EntranceYear", "2008", "Major", "数学系", "ClassName", "数学一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R13", "Name", "李明远", "EntranceYear", "2012", "Major", "信息管理系", "ClassName", "信管一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R14", "Name", "赵晓禾", "EntranceYear", "2020", "Major", "数学系", "ClassName", "数学二班", "StudyStatus", "在读"),
        Map.of("Id", "R15", "Name", "周子安", "EntranceYear", "2008", "Major", "自动化系", "ClassName", "自动化二班", "StudyStatus", "已毕业"),
        Map.of("Id", "R17", "Name", "林嘉宁", "EntranceYear", "2000", "Major", "中文系", "ClassName", "中文一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R18", "Name", "王清扬", "EntranceYear", "2008", "Major", "历史系", "ClassName", "历史二班", "StudyStatus", "已毕业"),
        Map.of("Id", "R19", "Name", "徐文静", "EntranceYear", "2012", "Major", "计算机系", "ClassName", "计算机一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R3", "Name", "董婷婷", "EntranceYear", "2000", "Major", "化学系", "ClassName", "理科一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R20", "Name", "朱浩然", "EntranceYear", "2020", "Major", "建筑系", "ClassName", "建筑二班", "StudyStatus", "在读"),
        Map.of("Id", "R21", "Name", "孙浩", "EntranceYear", "2000", "Major", "机械工程系", "ClassName", "机械一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R22", "Name", "许若晴", "EntranceYear", "2008", "Major", "外语系", "ClassName", "英语二班", "StudyStatus", "已毕业"),
        Map.of("Id", "R23", "Name", "宋宇航", "EntranceYear", "2012", "Major", "自动化系", "ClassName", "自动化一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R24", "Name", "梁欣", "EntranceYear", "2020", "Major", "数学系", "ClassName", "数学一班", "StudyStatus", "在读"),
        Map.of("Id", "R4", "Name", "刘国", "EntranceYear", "2020", "Major", "化学系", "ClassName", "理科二班", "StudyStatus", "在读"),
        Map.of("Id", "R6", "Name", "彭博", "EntranceYear", "2008", "Major", "数学系", "ClassName", "数学一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R8", "Name", "唐超", "EntranceYear", "2004", "Major", "物理系", "ClassName", "理学一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R7", "Name", "黄婷婷", "EntranceYear", "2008", "Major", "数学系", "ClassName", "数学一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R25", "Name", "吴晨", "EntranceYear", "2000", "Major", "信息管理系", "ClassName", "信管一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R26", "Name", "韩小雨", "EntranceYear", "2008", "Major", "中文系", "ClassName", "中文二班", "StudyStatus", "已毕业"),
        Map.of("Id", "R27", "Name", "蒋雪", "EntranceYear", "2012", "Major", "外语系", "ClassName", "英语一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R28", "Name", "范博文", "EntranceYear", "2020", "Major", "计算机系", "ClassName", "计算机二班", "StudyStatus", "在读"),
        Map.of("Id", "R29", "Name", "苏悦", "EntranceYear", "2000", "Major", "历史系", "ClassName", "历史一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R30", "Name", "叶明轩", "EntranceYear", "2008", "Major", "建筑系", "ClassName", "建筑一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R9", "Name", "杨婷婷", "EntranceYear", "2004", "Major", "物理系", "ClassName", "理学一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R31", "Name", "高阳", "EntranceYear", "2012", "Major", "机械工程系", "ClassName", "机械二班", "StudyStatus", "已毕业"),
        Map.of("Id", "R32", "Name", "罗晓月", "EntranceYear", "2020", "Major", "材料科学与工程系", "ClassName", "材料一班", "StudyStatus", "在读"),
        Map.of("Id", "R11", "Name", "董国", "EntranceYear", "2004", "Major", "自动化系", "ClassName", "自动化一班", "StudyStatus", "已毕业"),
        Map.of("Id", "R12", "Name", "张三石", "EntranceYear", "2012", "Major", "材料科学与工程系", "ClassName", "材料二班", "StudyStatus", "已毕业"),
        Map.of("Id", "R10", "Name", "徐鹏", "EntranceYear", "2020", "Major", "物理系", "ClassName", "理学二班", "StudyStatus", "在读"),
        Map.of("Id", "R16", "Name", "沈静宜", "EntranceYear", "2020", "Major", "信息管理系", "ClassName", "信管二班", "StudyStatus", "在读")
    );

    public void Page_Load(Object sender, EventArgs e) {
        if (!isPostBack()) {
            getPageManager().requireModules(ClientModule.GridFind);
            bindPage();
        }
    }

    // 先按已生效的查询年份取总数，再只绑定当前页的学生。
    private void bindPage() {
        String year = hfYear.getText();
        var students = STUDENTS.stream()
            .filter(row -> year == null || year.isEmpty() || row.get("EntranceYear").equals(year))
            .toList();
        Grid1.setRecordCount(students.size());
        Grid1.setDataSource(students.stream()
            .skip((long) Grid1.getPageIndex() * Grid1.getPageSize())
            .limit(Grid1.getPageSize())
            .toList());
        Grid1.dataBind();
    }

    public void Grid1_PageIndexChanged(Object sender, GridPageEventArgs e) {
        bindPage();
    }

    public void tbxYear_Search(Object sender, EventArgs e) {
        // 回车、放大镜、失焦或清空图标都使用当前年份重新查询。
        hfYear.setText(tbxYear.getText().trim());
        Grid1.setPageIndex(0);
        bindPage();
    }
}
