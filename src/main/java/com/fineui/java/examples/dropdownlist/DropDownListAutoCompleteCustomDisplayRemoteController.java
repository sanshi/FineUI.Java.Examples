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

/** 搜索项目时一并返回说明，选中后可以直接回填表单。 */
@RestController
public class DropDownListAutoCompleteCustomDisplayRemoteController {
    private record Project(String value, String text, String description) {}
    public record Candidate(String value, String text, Map<String, String> attrs) {}

    private static final List<Project> PROJECTS = List.of(
            new Project("jquery", "jQuery", "the write less, do more, JavaScript library"),
            new Project("jquery-ui", "jQuery UI", "the official user interface library for jQuery"),
            new Project("sizzlejs", "Sizzle JS", "a pure-JavaScript CSS selector engine"));

    @GetMapping("/drop-down-list/auto-complete-custom-display-remote/search-result")
    public List<Candidate> search(@RequestParam(defaultValue = "") String query,
            @RequestParam(required = false) String selectedValues) {
        var matches = PROJECTS.stream();
        if (selectedValues != null) {
            List<String> selected;
            try {
                selected = Json.parse(selectedValues, new TypeReference<List<String>>() {});
            } catch (IllegalArgumentException ex) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "项目编号列表格式不正确。", ex);
            }
            matches = matches.filter(project -> selected != null && selected.contains(project.value()));
        } else {
            String keyword = query.toLowerCase(Locale.ROOT);
            matches = matches.filter(project -> project.text().toLowerCase(Locale.ROOT).contains(keyword)
                    || project.description().toLowerCase(Locale.ROOT).contains(keyword));
        }
        return matches.map(project -> new Candidate(project.value(), project.text(),
                Map.of("data-description", project.description()))).toList();
    }
}
