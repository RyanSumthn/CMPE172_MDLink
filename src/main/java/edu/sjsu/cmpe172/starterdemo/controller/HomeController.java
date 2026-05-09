package edu.sjsu.cmpe172.starterdemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(@RequestParam(value = "error", required = false) String error,
                       Model model) {
        model.addAttribute("error", error);
        //defaults from demo are providerId=1, userId=1
        model.addAttribute("defaultProviderId", 1);
        model.addAttribute("defaultUserId", 1);
        model.addAttribute("defaultDate", "2026-03-12");
        return "home";
    }
}
