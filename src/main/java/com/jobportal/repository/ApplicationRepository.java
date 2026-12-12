package com.jobportal.repository;

import com.jobportal.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByJobAndSeeker(Job job, User seeker);
    List<Application> findBySeekerOrderByIdDesc(User seeker);
    List<Application> findByJobPostedByOrderByIdDesc(User poster);
    void deleteByJob(Job job);
}
