package com.bloodplaza.bloodplaza.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String homePage() {
        return "index"; // loads index.html (homepage)
    }

    @GetMapping("/admin-login")
    public String adminLoginPage() {
        return "admin/admin-login";
    }

    @GetMapping("/hospital-login")
    public String hospitalLoginPage() {
        return "hospital/hospital-login";
    }

    @GetMapping("/donor-login")
    public String donorLoginPage() {
        return "donor/donor-login";
    }
}
