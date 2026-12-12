package com.jobportal.controller;

import com.jobportal.dto.*;
import com.jobportal.service.PortalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/jobs") @RequiredArgsConstructor
public class ApiController {
    private final PortalService service;

    @GetMapping List<JobResponse> search(@RequestParam(defaultValue = "") String q) {
        return service.search(q).stream().map(JobResponse::from).toList();
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    JobResponse post(@Valid @RequestBody JobForm form, @SessionAttribute("email") String email) {
        return JobResponse.from(service.post(form, email));
    }
    @PostMapping(value = "/{id}/apply", consumes = "application/json") @ResponseStatus(HttpStatus.CREATED)
    void apply(@PathVariable Long id, @RequestBody Map<String, String> body, @SessionAttribute("email") String email) {
        service.apply(id, body.get("resume"), email);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id, @SessionAttribute("email") String email) { service.delete(id, email); }
}
