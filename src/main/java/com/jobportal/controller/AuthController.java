package com.jobportal.controller;

import com.jobportal.dto.RegisterForm;
import com.jobportal.service.PortalService;
import com.jobportal.entity.User;
import jakarta.servlet.http.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller @RequiredArgsConstructor
public class AuthController {
    private final PortalService service;

    @GetMapping("/") String home() { return "redirect:/login"; }
    @GetMapping("/login") String login() { return "login"; }
    @PostMapping("/login")
    String signIn(@RequestParam String email, @RequestParam String password,
                  @RequestParam User.Role role, HttpServletRequest request) {
        var user = service.authenticate(email, password);
        if (user.isEmpty()) return "redirect:/login?error";
        if (user.get().getRole() != role) return "redirect:/login?wrongRole";
        startSession(request, user.get());
        return role == User.Role.POSTER ? "redirect:/poster" : "redirect:/seeker";
    }

    @PostMapping("/logout") String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }

    static void startSession(HttpServletRequest request, User user) {
        HttpSession session = request.getSession();
        request.changeSessionId(); // prevents session fixation
        session.setAttribute("email", user.getEmail());
        session.setAttribute("role", user.getRole());
    }

    @GetMapping("/register") String form(Model m) { m.addAttribute("form", new RegisterForm()); return "register"; }

    @PostMapping("/register")
    String register(@Valid @ModelAttribute("form") RegisterForm form, BindingResult result) {
        if (!result.hasFieldErrors("email") && service.emailTaken(form.getEmail()))
            result.rejectValue("email", "taken", "This email is already registered");
        if (result.hasErrors()) return "register";
        service.register(form);
        return "redirect:/login?registered";
    }
}
