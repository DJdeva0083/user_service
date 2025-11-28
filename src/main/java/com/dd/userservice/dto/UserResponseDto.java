package com.dd.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class UserResponseDto {

    private Long userId;

    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number")
    @NotBlank
    private String phoneNumber;

    @NotNull(message = "Date of birth cannot be null")
    private LocalDate dob;

    @Email(message = "Invalid email format")
    @NotBlank
    private String emailId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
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

    public UserResponseDto(Long userId, String phoneNumber, LocalDate dob, String emailId) {
        this.userId = userId;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
        this.emailId = emailId;
    }

    // password intentionally excluded
}
