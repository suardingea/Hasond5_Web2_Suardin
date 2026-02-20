package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello Suardin from about page");
        model.addAttribute("TempatTanggalLahir", "Jakarta, 1 Feb 2000");
        model.addAttribute("Alamat", "Bandung, Indonesia");
        model.addAttribute("Email", "suardingea993@gmail.com");
        model.addAttribute("noTelepon", "082318035941");
        model.addAttribute("pendidikan", "S1 Teknik Informatika");
        model.addAttribute("hobi", "Badminton");

        return "about";
    }
}