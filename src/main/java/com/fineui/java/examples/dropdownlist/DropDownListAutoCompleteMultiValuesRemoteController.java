package com.fineui.java.examples.dropdownlist;

import com.fineui.java.examples.code.Json;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.type.TypeReference;

/** 多值自动完成的远程候选项接口。 */
@RestController
public class DropDownListAutoCompleteMultiValuesRemoteController {

    private static final List<String> LANGUAGES = List.of(
            "ActionScript", "AppleScript", "Asp", "BASIC", "C", "C++", "Clojure",
            "COBOL", "ColdFusion", "Erlang", "Fortran", "Groovy", "Haskell", "Java",
            "JavaScript", "Lisp", "Perl", "PHP", "Python", "Ruby", "Scala", "Scheme");

    @GetMapping("/drop-down-list/auto-complete-multi-values-remote/search-result")
    public List<Map<String, String>> searchResult(@RequestParam(defaultValue = "") String query,
            @RequestParam(required = false) String selectedValues) {
        var languages = LANGUAGES.stream();
        if (selectedValues != null) {
            List<String> selected;
            try {
                selected = Json.parse(selectedValues, new TypeReference<List<String>>() {});
            } catch (IllegalArgumentException ex) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "语言列表格式不正确。", ex);
            }
            // 未传参数时按关键字搜索，显式传入空列表或 null 时没有要回显的语言。
            languages = languages.filter(language -> selected != null && selected.contains(language));
        } else {
            String keyword = query.toLowerCase(Locale.ROOT);
            languages = languages.filter(language -> language.toLowerCase(Locale.ROOT).contains(keyword));
        }
        return languages.map(language -> Map.of("value", language, "text", language)).toList();
    }
}
