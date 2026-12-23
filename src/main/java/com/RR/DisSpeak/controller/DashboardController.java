package com.RR.DisSpeak.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("servers", List.of());
        return "dashboard";
    }
    /** La radice del sito porta alla dashboard (o al login, se non si è autenticati). */
    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

}
