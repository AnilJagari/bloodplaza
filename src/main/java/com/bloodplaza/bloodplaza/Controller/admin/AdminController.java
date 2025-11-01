package com.bloodplaza.bloodplaza.controller.admin;

import com.bloodplaza.bloodplaza.model.Admin;
import com.bloodplaza.bloodplaza.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ====== LOGIN ======
    @GetMapping("/login")
    public String loginPage() {
        return "admin/admin-login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username,
                              @RequestParam String password,
                              Model model,
                              HttpSession session) {

        return adminService.validateLogin(username, password)
                .map(admin -> {
                    session.setAttribute("loggedAdmin", admin);
                    return "redirect:/admin/dashboard";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid username or password");
                    return "admin/admin-login";
                });
    }

    // ====== SIGNUP ======
    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin/admin-signup";
    }

    @PostMapping("/signup")
    public String registerAdmin(@ModelAttribute Admin admin,
                                Model model,
                                HttpSession session) {
        Admin savedAdmin = adminService.saveAdmin(admin);
        session.setAttribute("loggedAdmin", savedAdmin);
        return "redirect:/admin/dashboard";
    }

    // ====== DASHBOARD ======
    @GetMapping("/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        Admin admin = (Admin) session.getAttribute("loggedAdmin");
        if (admin == null) {
            return "redirect:/admin/login";
        }

        // ✅ Ensure state, district, and mandal are loaded from DB
        model.addAttribute("admin", admin);
        return "admin/admin-dashboard";
    }

    // ====== LOGOUT ======
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
