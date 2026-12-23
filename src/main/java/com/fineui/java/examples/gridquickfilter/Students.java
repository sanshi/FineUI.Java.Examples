package com.fineui.java.examples.gridquickfilter;

import java.util.List;
import java.util.Map;

// 两种分页使用相同的九条记录，第一页没有化学系学生。
final class Students {
    static final List<Map<String, String>> ALL = List.of(
        Map.of("Id", "S01", "Name", "张萍萍", "Major", "材料系", "ClassName", "一班"),
        Map.of("Id", "S02", "Name", "刘国", "Major", "数学系", "ClassName", "二班"),
        Map.of("Id", "S03", "Name", "周安", "Major", "物理系", "ClassName", "一班"),
        Map.of("Id", "S04", "Name", "陈飞", "Major", "化学系", "ClassName", "一班"),
        Map.of("Id", "S05", "Name", "董婷婷", "Major", "材料系", "ClassName", "二班"),
        Map.of("Id", "S06", "Name", "赵晓东", "Major", "化学系", "ClassName", "二班"),
        Map.of("Id", "S07", "Name", "李明远", "Major", "化学系", "ClassName", "一班"),
        Map.of("Id", "S08", "Name", "宋颖", "Major", "物理系", "ClassName", "二班"),
        Map.of("Id", "S09", "Name", "朱锦", "Major", "化学系", "ClassName", "二班")
    );

    private Students() {
    }
}
