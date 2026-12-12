package com.jobportal.dto;

import com.jobportal.entity.User;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterForm {
    @NotBlank @Size(max = 100) private String name;
    @NotBlank @Email @Size(max = 150) private String email;
    @NotBlank @Size(min = 6, max = 60) private String password;
    @NotNull private User.Role role = User.Role.SEEKER;
}
