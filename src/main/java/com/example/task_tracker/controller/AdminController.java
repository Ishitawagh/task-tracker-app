package com.example.task_tracker.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private static boolean ready = true;

    @PostMapping("/simulate-unready")
    public String simulateUnready() {
        ready = false;
        return "Application marked as UNREADY";
    }

    @PostMapping("/simulate-ready")
    public String simulateReady() {
        ready = true;
        return "Application marked as READY";
    }

    @PostMapping("/simulate-crash")
    public void simulateCrash() {
        System.exit(1); // kills the JVM, ECS/K8s will restart it
    }

    // custom health indicator for readiness
    @GetMapping("/health/readiness")
    public String readiness() {
        return ready ? "READY" : "NOT READY";
    }
}
