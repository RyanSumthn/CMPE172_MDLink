package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.service.SlotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/providers")
public class SlotController {
    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @GetMapping("/{providerId}/slots")
    public String slots(@PathVariable long providerId,
                        @RequestParam String date,
                        @RequestParam(required = false, defaultValue = "1") long userId,
                        Model model) {
        model.addAttribute("providerId", providerId);
        model.addAttribute("date", date);
        model.addAttribute("userId", userId);
        model.addAttribute("slots", slotService.getAvailableSlots(providerId, date));
        return "slots";
    }
}
