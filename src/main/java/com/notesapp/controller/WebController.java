package com.notesapp.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Slf4j
public class WebController {
    
    /**
     * Home page
     */
    @GetMapping("/")
    public String home() {
        log.info("Serving home page");
        return "index";
    }
    
    /**
     * Users page
     */
    @GetMapping("/users")
    public String users() {
        log.info("Serving users page");
        return "users";
    }
    
    /**
     * Notes page
     */
    @GetMapping("/notes")
    public String notes() {
        log.info("Serving notes page");
        return "notes";
    }

    /**
     * Login choice page
     */
    @GetMapping("/login/choice")
    public String loginChoice() {
        log.info("Serving login choice page");
        return "login-choice";
    }

    /**
     * Admin login page
     */
    @GetMapping("/login/admin")
    public String loginAdmin() {
        log.info("Serving admin login page");
        return "login-admin";
    }

    /**
     * User login page
     */
    @GetMapping("/login/user")
    public String loginUser() {
        log.info("Serving user login page");
        return "login-user";
    }

    /**
     * Login page (default)
     */
    @GetMapping("/login")
    public String login() {
        log.info("Serving login choice page");
        return "login-choice";
    }
}

