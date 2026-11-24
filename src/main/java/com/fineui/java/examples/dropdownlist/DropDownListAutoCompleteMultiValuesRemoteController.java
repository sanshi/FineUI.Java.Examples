package com.fineui.java.examples.dropdownlist;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** 多值自动完成的远程候选项接口。 */
@RestController
public class DropDownListAutoCompleteMultiValuesRemoteController {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final List<String> LANGUAGES = List.of(
            "ActionScript", "AppleScript", "Asp", "BASIC", "C", "C++", "Clojure",
            "COBOL", "ColdFusion", "Erlang", "Fortran", "Groovy", "Haskell", "Java",
            "JavaScript", "Lisp", "Perl", "PHP", "Python", "Ruby", "Scala", "Scheme");

    @GetMapping("/drop-down-list/auto-complete-multi-values-remote/search-result")
    public List<Map<String, String>> searchResult(@RequestParam(defaultValue = "") String query,
            @RequestParam(required = false) String selectedValues) throws JsonProcessingException {
        var languages = LANGUAGES.stream();
        if (selectedValues != null) {
            var selected = Arrays.asList(MAPPER.readValue(selectedValues, String[].class));
            languages = languages.filter(selected::contains);
        } else {
            String keyword = query.toLowerCase(Locale.ROOT);
            languages = languages.filter(language -> language.toLowerCase(Locale.ROOT).contains(keyword));
        }
        return languages.map(language -> Map.of("value", language, "text", language)).toList();
    }
}
