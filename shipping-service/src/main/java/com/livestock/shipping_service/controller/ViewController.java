package com.livestock.shipping_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // IMPORTANT: Not @RestController
public class ViewController {

    // Browser URL: http://localhost:8081/ui/ships
    @GetMapping("/ui/ships")
    public String showDashboard() {
        return "home"; // This tells Spring: "Look for ships.html in templates folder"
    }

}