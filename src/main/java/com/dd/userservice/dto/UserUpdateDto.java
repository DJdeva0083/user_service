package com.dd.userservice.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor    @AllArgsConstructor
public class UserUpdateDto {
    @Email(message = "Invalid email format")
    private String emailId;

    @Size(min = 8, max = 64)  // ← NO @NotBlank - optional
    private String password;

    @Pattern(regexp = "^[6-9]\\d{9}$")
    private String phoneNumber;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dob;

    @Pattern(regexp = "USER|ADMIN|MANAGER")
    private String role;
}
