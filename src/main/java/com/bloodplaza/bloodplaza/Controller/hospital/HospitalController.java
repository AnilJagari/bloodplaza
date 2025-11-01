package com.bloodplaza.bloodplaza.controller.hospital;

import com.bloodplaza.bloodplaza.model.Hospital;
import com.bloodplaza.bloodplaza.service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    @GetMapping("/login")
    public String loginPage() {
        return "hospital/hospital-login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password, Model model) {
        return hospitalService.validateLogin(username, password)
                .map(h -> "redirect:/hospital/dashboard")
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid username or password");
                    return "hospital/hospital-login";
                });
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("hospital", new Hospital());
        return "hospital/hospital-signup";
    }

    @PostMapping("/signup")
    public String registerHospital(@ModelAttribute Hospital hospital, Model model) {
        hospitalService.saveHospital(hospital);
        model.addAttribute("message", "Hospital registered successfully!");
        return "hospital/hospital-success";
    }

    @GetMapping("/dashboard")
    public String hospitalDashboard() {
        return "hospital/hospital-success";
    }
}
