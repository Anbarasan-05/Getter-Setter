package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/admin")
    public Admin getAdmin() {

        Admin admin = new Admin(1, "Anbarasan", "SUPER_ADMIN");

        return admin;
    }

    @GetMapping("/login")
    public String login() {

        Admin admin = new Admin(1, "Anbarasan", "SUPER_ADMIN");

        return admin.login(); 
    }
}
