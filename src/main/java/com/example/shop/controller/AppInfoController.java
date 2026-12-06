package com.example.shop.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/** GET /api/info - public endpoint, values are read from application.properties */
@RestController
public class AppInfoController {

    private final String studentId;
    private final String applicationName;
    private final String version;

    public AppInfoController(@Value("${app.student-id}") String studentId,
                             @Value("${app.name}") String applicationName,
                             @Value("${app.version}") String version) {
        this.studentId = studentId;
        this.applicationName = applicationName;
        this.version = version;
    }

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of(
                "studentId", studentId,
                "applicationName", applicationName,
                "version", version
        );
    }
}
