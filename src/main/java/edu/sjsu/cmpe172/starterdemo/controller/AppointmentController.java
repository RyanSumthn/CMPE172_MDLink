package edu.sjsu.cmpe172.starterdemo.controller;

import edu.sjsu.cmpe172.starterdemo.service.AppointmentService;
import edu.sjsu.cmpe172.starterdemo.service.SlotAlreadyBookedException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppointmentController {
    private static final Logger log = LoggerFactory.getLogger(AppointmentController.class);

    private final AppointmentService apptService;

    public AppointmentController(AppointmentService apptService) {
        this.apptService = apptService;
    }

    @GetMapping("/book")
    public String bookForm(@RequestParam long slotId,
                           @RequestParam long userId,
                           @RequestParam(required = false, defaultValue = "1") long serviceId,
                           Model model) {
        log.info("GET /book requested: slotId={}, userId={}, serviceId={}", slotId, userId, serviceId);

        model.addAttribute("slotId", slotId);
        model.addAttribute("userId", userId);
        model.addAttribute("serviceId", serviceId);
        return "book";
    }

    @PostMapping("/appointments")
    public String create(@RequestParam long userId,
                         @RequestParam long slotId,
                         @RequestParam long serviceId) {
        log.info("POST /appointments received: userId={}, slotId={}, serviceId={}", userId, slotId, serviceId);

        try {
            long apptId = apptService.book(userId, slotId, serviceId);
            log.info("POST /appointments succeeded: appointmentId={}", apptId);
            return "redirect:/appointments/" + apptId + "/confirm";
        } catch (SlotAlreadyBookedException e) {
            log.warn("POST /appointments conflict: slotId={} already booked for userId={}", slotId, userId);
            return "redirect:/?error=Slot%20already%20booked";
        } catch (Exception e) {
            log.error("POST /appointments unexpected failure: userId={}, slotId={}, serviceId={}",
                    userId, slotId, serviceId, e);
            return "redirect:/?error=Unexpected%20booking%20error";
        }
    }

    @GetMapping("/appointments/{id}/confirm")
    public String confirm(@PathVariable long id, Model model) {
        log.info("GET /appointments/{}/confirm requested", id);

        model.addAttribute("appointmentId", id);
        return "confirm";
    }
}