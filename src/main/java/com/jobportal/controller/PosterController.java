package com.jobportal.controller;

import com.jobportal.dto.JobForm;
import com.jobportal.entity.Application;
import com.jobportal.service.PortalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller @RequestMapping("/poster") @RequiredArgsConstructor
public class PosterController {
    private final PortalService service;

    @GetMapping String dashboard(Model m, @SessionAttribute("email") String email) {
        m.addAttribute("form", new JobForm());
        return page(m, email);
    }
    @PostMapping("/jobs")
    String post(@Valid @ModelAttribute("form") JobForm form, BindingResult result, Model m, @SessionAttribute("email") String email) {
        if (result.hasErrors()) return page(m, email);
        service.post(form, email);
        return "redirect:/poster?posted";
    }
    @PostMapping("/jobs/{id}/delete") String delete(@PathVariable Long id, @SessionAttribute("email") String email) {
        service.delete(id, email);
        return "redirect:/poster";
    }
    @PostMapping("/applications/{id}")
    String status(@PathVariable Long id, @RequestParam Application.Status status, @SessionAttribute("email") String email) {
        service.setStatus(id, status, email);
        return "redirect:/poster";
    }
    private String page(Model m, String email) {
        m.addAttribute("jobs", service.jobsBy(email));
        m.addAttribute("applicants", service.applicantsFor(email));
        m.addAttribute("statuses", Application.Status.values());
        return "poster";
    }
}
