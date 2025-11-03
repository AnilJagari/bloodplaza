package com.bloodplaza.bloodplaza.controller.hospital;

import com.bloodplaza.bloodplaza.model.Hospital;
import com.bloodplaza.bloodplaza.service.HospitalService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    // ===== LOGIN PAGE =====
    @GetMapping("/login")
    public String loginPage() {
        return "hospital/hospital-login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username,
                              @RequestParam String password,
                              Model model,
                              HttpSession session) {

        return hospitalService.validateLogin(username, password)
                .map(hospital -> {
                    session.setAttribute("loggedHospital", hospital);
                    return "redirect:/hospital/dashboard";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid username or password");
                    return "hospital/hospital-login";
                });
    }

    // ===== SIGNUP PAGE =====
    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("hospital", new Hospital());
        return "hospital/hospital-signup";
    }

    @PostMapping("/signup")
    public String registerHospital(@ModelAttribute Hospital hospital,
                                   Model model,
                                   HttpSession session) {
        Hospital savedHospital = hospitalService.saveHospital(hospital);
        session.setAttribute("loggedHospital", savedHospital);
        return "redirect:/hospital/dashboard";
    }

    // ===== DASHBOARD =====
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Hospital hospital = (Hospital) session.getAttribute("loggedHospital");
        if (hospital == null) {
            return "redirect:/hospital/login";
        }
        model.addAttribute("hospital", hospital);
        return "hospital/hospital-dashboard";
    }

    // ===== LOGOUT =====
    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/hospital/login";
    }
}
