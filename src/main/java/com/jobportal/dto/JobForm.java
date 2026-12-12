package com.jobportal.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class JobForm {
    @NotBlank @Size(max = 100) private String companyName;
    @NotBlank @Size(max = 120) private String title;
    @Size(max = 100) private String location;
    @NotBlank @Size(max = 5000) private String description;
}
