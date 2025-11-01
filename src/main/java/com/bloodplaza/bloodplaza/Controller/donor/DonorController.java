package com.bloodplaza.bloodplaza.controller.donor;

import com.bloodplaza.bloodplaza.model.Donor;
import com.bloodplaza.bloodplaza.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/donor")
public class DonorController {

    @Autowired
    private DonorService donorService;

    @GetMapping("/login")
    public String loginPage() {
        return "donor/donor-login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password, Model model) {
        return donorService.validateLogin(username, password)
                .map(d -> "redirect:/donor/dashboard")
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid username or password");
                    return "donor/donor-login";
                });
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("donor", new Donor());
        return "donor/donor-signup";
    }

    @PostMapping("/signup")
    public String registerDonor(@ModelAttribute Donor donor, Model model) {
        donorService.saveDonor(donor);
        model.addAttribute("message", "Donor registered successfully!");
        return "donor/donor-success";
    }

    @GetMapping("/dashboard")
    public String donorDashboard() {
        return "donor/donor-success";
    }
}
