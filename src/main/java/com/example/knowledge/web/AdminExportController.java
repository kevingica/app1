package com.example.knowledge.web;

import com.example.knowledge.domain.Runbook;
import com.example.knowledge.repo.RunbookRepository;
import com.example.knowledge.repo.ServiceRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

@RestController
@RequestMapping("/admin/export")
@Tag(name = "Admin Export")
public class AdminExportController {

    private final RunbookRepository runbooks;
    @SuppressWarnings("unused")
    private final ServiceRepository services;

    public AdminExportController(RunbookRepository runbooks, ServiceRepository services) {
        this.runbooks = runbooks;
        this.services = services;
    }

    @GetMapping(value = "/runbooks", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> exportRunbooks() {
        List<Map<String,Object>> items = new ArrayList<>();
        for (Runbook r : runbooks.findAll()) {
            Map<String,Object> m = new HashMap<>();
            m.put("id", r.getId());
            m.put("service", r.getService() != null ? r.getService().getName() : null);
            m.put("title", r.getTitle());
            m.put("severity", r.getSeverity());
            m.put("markdown", r.getMarkdown());
            items.add(m);
        }
        return Map.of("type", "runbooks", "items", items);
    }

    @GetMapping(value = "/docs", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> exportDocs() throws IOException {
        // Resolve docs from the project root, regardless of where the app is launched
        Path root = Paths.get(System.getProperty("user.dir"), "docs");
        List<Map<String,String>> items = new ArrayList<>();

        if (Files.exists(root)) {
            try (var paths = Files.walk(root)) {
                paths.filter(p -> Files.isRegularFile(p) && p.toString().toLowerCase().endsWith(".md"))
                        .forEach(p -> {
                            try {
                                String rel = root.relativize(p).toString().replace("\\", "/");
                                String text = Files.readString(p, StandardCharsets.UTF_8);
                                items.add(Map.of("path", "docs/" + rel, "text", text));
                            } catch (IOException ignored) { }
                        });
            }
        }
        return Map.of("type", "docs", "items", items);
    }
}