package com.example.knowledge.web;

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
public class SourceExportController {

    @GetMapping(value = "/source", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> exportSource() throws IOException {
        Path root = Paths.get(
                System.getProperty("user.dir"),
                "src", "main", "java", "com", "example", "knowledge"
        );
        List<Map<String,String>> items = new ArrayList<>();

        if (Files.exists(root)) {
            try (var paths = Files.walk(root)) {
                paths.filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".java"))
                        .forEach(p -> {
                            try {
                                String rel = root.relativize(p).toString().replace("\\", "/");
                                String text = Files.readString(p, StandardCharsets.UTF_8);
                                items.add(Map.of(
                                        "path", "src/main/java/com/example/knowledge/" + rel,
                                        "language", "java",
                                        "text", text
                                ));
                            } catch (IOException ignored) { }
                        });
            }
        }
        return Map.of("type", "source", "items", items);
    }
}
