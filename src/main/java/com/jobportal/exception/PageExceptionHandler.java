package com.jobportal.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.servlet.http.HttpServletResponse;

@ControllerAdvice(assignableTypes = {com.jobportal.controller.PosterController.class, com.jobportal.controller.SeekerController.class})
public class PageExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    String handle(ResponseStatusException e, Model m, HttpServletResponse res) {
        res.setStatus(e.getStatusCode().value());
        m.addAttribute("message", e.getReason());
        return "problem";
    }
}
