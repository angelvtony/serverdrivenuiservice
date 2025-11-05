package com.example.serverdrivenui.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class LayoutController {

    @GetMapping
    public Map<String, Object> getRoot() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Server Driven UI API");
        response.put("version", "1.0.0");
        response.put("endpoints", List.of("/layout/dashboard"));
        return response;
    }

    @GetMapping("/layout/dashboard")
    public Map<String, Object> getDashboardLayout() {
        List<Map<String, Object>> layout = new ArrayList<>();

        layout.add(Map.of("type", "text", "text", "Welcome back, Angel!"));
        layout.add(Map.of("type", "image", "url", "https://picsum.photos/200"));
        layout.add(Map.of("type", "card", "title", "Your Balance", "value", "₹5,000"));
        layout.add(Map.of("type", "card", "title", "Today's Expenses", "value", "₹250"));
        layout.add(Map.of("type", "button", "text", "sugalle"));

        layout.add(Map.of(
                "type", "radio",
                "options", List.of("Option 1", "Option 2", "Option 3"),
                "selected", 2
        ));

        Map<String, Object> response = new HashMap<>();
        response.put("layout", layout);

        return response;
    }
}

