package com.dd.userservice.dto;
import com.dd.userservice.entity.UserRole;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

import java.time.LocalDate;


public class UserInputDto {

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian phone number")
    @Column(nullable = false, unique = true, length = 10)
    private String phoneNumber;

    private boolean active = true;

    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    @Column(nullable = false)
    private LocalDate dob;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String emailId;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
    @Column(nullable = false)
    private String password;


    @NotBlank(message = "Role is required")
    @Pattern(
            regexp = "USER|ADMIN|MANAGER",
            message = "Role must be USER, ADMIN, or MANAGER"
    )
    private String role;

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public UserInputDto(String phoneNumber, boolean active, LocalDate dob, String emailId, String password) {
        this.phoneNumber = phoneNumber;
        this.active = active;
        this.dob = dob;
        this.emailId = emailId;
        this.password = password;
    }
}
