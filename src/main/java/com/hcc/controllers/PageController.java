package com.hcc.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "dashboard.html";
    }

    @GetMapping("/assignments")
    public String assignmentsPage() {
        return "assignments.html";
    }

    @GetMapping("/reviewer")
    public String reviewerPage() {
        return "reviewer.html";
    }
}
