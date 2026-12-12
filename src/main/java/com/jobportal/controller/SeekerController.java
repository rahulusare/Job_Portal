package com.jobportal.controller;

import com.jobportal.entity.Application;
import com.jobportal.service.PortalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@Controller @RequestMapping("/seeker") @RequiredArgsConstructor
public class SeekerController {
    private final PortalService service;

    @GetMapping String dashboard(@RequestParam(defaultValue = "") String q, Model m, @SessionAttribute("email") String email) {
        var mine = service.applicationsOf(email);
        m.addAttribute("q", q);
        m.addAttribute("jobs", service.search(q));
        m.addAttribute("applications", mine);
        m.addAttribute("appliedIds", mine.stream().map(a -> a.getJob().getId()).collect(Collectors.toSet()));
        return "seeker";
    }
    @PostMapping("/apply/{id}")
    String apply(@PathVariable Long id, @RequestParam String resume, @SessionAttribute("email") String email) {
        service.apply(id, resume, email);
        return "redirect:/seeker?applied";
    }
}
