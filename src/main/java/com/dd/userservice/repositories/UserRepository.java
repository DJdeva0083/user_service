package com.dd.userservice.repositories;

import com.dd.userservice.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailId(@Email(message = "Invalid email format") @NotBlank String emailId);
    boolean existsByEmailId(@Email(message = "Invalid email format") @NotBlank String emailId);
    // Additional query methods can be defined here if needed


}
