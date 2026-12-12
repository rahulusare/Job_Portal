package com.jobportal.dto;

import com.jobportal.entity.Job;

public record JobResponse(Long id, String companyName, String title, String location, String description) {
    public static JobResponse from(Job j) {
        return new JobResponse(j.getId(), j.getCompanyName(), j.getTitle(), j.getLocation(), j.getDescription());
    }
}
