package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    @Value("${app.student-id}")
    private String studentId;

    @Value("${app.name}")
    private String applicationName;

    @Value("${app.version}")
    private String version;

    @GetMapping
    public Map<String, String> info() {
        Map<String, String> result = new LinkedHashMap<>();
        result.put("studentId", studentId);
        result.put("applicationName", applicationName);
        result.put("version", version);
        return result;
    }
}