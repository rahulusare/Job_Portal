package com.jobportal.service;

import com.jobportal.dto.*;
import com.jobportal.entity.*;
import com.jobportal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import com.jobportal.config.Passwords;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service @RequiredArgsConstructor @Transactional
public class PortalService {
    private final UserRepository users;
    private final JobRepository jobs;
    private final ApplicationRepository applications;

    public User user(String email) { return users.findByEmail(email.toLowerCase()).orElseThrow(() -> notFound("User")); }
    public boolean emailTaken(String email) { return users.findByEmail(email.toLowerCase()).isPresent(); }

    public void register(RegisterForm f) {
        User u = new User();
        u.setName(f.getName()); u.setEmail(f.getEmail().toLowerCase());
        u.setPassword(Passwords.hash(f.getPassword())); u.setRole(f.getRole());
        users.save(u);
    }
    public Optional<User> authenticate(String email, String password) {
        return users.findByEmail(email.toLowerCase()).filter(u -> Passwords.matches(password, u.getPassword()));
    }
    public List<Job> search(String q) { return jobs.search(q == null ? "" : q.trim()); }
    public List<Job> jobsBy(String email) { return jobs.findByPostedByOrderByIdDesc(user(email)); }

    public Job post(JobForm f, String email) {
        Job j = new Job();
        j.setCompanyName(f.getCompanyName()); j.setTitle(f.getTitle());
        j.setLocation(f.getLocation()); j.setDescription(f.getDescription());
        j.setPostedBy(user(email));
        return jobs.save(j);
    }
    public void delete(Long id, String email) {
        Job j = jobs.findById(id).orElseThrow(() -> notFound("Job"));
        checkOwner(j, email);
        applications.deleteByJob(j);
        jobs.delete(j);
    }
    public void apply(Long jobId, String resume, String email) {
        if (resume == null || resume.isBlank() || resume.length() > 3000)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resume summary must be 1 to 3000 characters");
        Job job = jobs.findById(jobId).orElseThrow(() -> notFound("Job"));
        User seeker = user(email);
        if (applications.existsByJobAndSeeker(job, seeker))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You have already applied for this job");
        Application a = new Application();
        a.setJob(job); a.setSeeker(seeker); a.setResume(resume);
        applications.save(a);
    }
    public List<Application> applicationsOf(String email) { return applications.findBySeekerOrderByIdDesc(user(email)); }
    public List<Application> applicantsFor(String email) { return applications.findByJobPostedByOrderByIdDesc(user(email)); }

    public void setStatus(Long id, Application.Status status, String email) {
        Application a = applications.findById(id).orElseThrow(() -> notFound("Application"));
        checkOwner(a.getJob(), email);
        a.setStatus(status);
    }
    private void checkOwner(Job j, String email) {
        if (!j.getPostedBy().getEmail().equalsIgnoreCase(email))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This job belongs to another account");
    }
    private ResponseStatusException notFound(String what) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, what + " not found");
    }
}
