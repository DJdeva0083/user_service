package com.dd.userservice.serviceImplementation;

import java.util.*;

import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
import com.dd.userservice.dto.UserUpdateDto;
import com.dd.userservice.entity.User;
import com.dd.userservice.entity.UserRole;
import com.dd.userservice.exception.UserException;
import com.dd.userservice.mapper.UserMapper;
import com.dd.userservice.repositories.UserRepository;
import com.dd.userservice.service.UserService;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;


@Service
@RequiredArgsConstructor
public class userServiceImpl implements UserService {

    @Autowired
    private final UserRepository userRepository;
     @Autowired
    private final UserMapper userMapper;
     @Autowired
    private final PasswordEncoder passwordEncoder;



    

    


    private static final Logger logger = LoggerFactory.getLogger(userServiceImpl.class);



    public UserResponseDto createUser(UserInputDto userDto)  {
        logger.info("Creating user with email={}", userDto.getEmailId());

        if (userRepository.findByEmailId(userDto.getEmailId()).isPresent()) {
            logger.warn("User creation failed: duplicate email={}", userDto.getEmailId());
            throw new UserException("User with this email already exists", HttpStatus.CONFLICT);
        }
        User newUser = userMapper.toEntity(userDto);
        newUser.setActive(true);
        newUser.setPassword(passwordEncoder.encode(userDto.getPassword()));

        return userMapper.toResponseDto(userRepository.save(newUser));

    }

@Override
public UserResponseDto reactivateUser(String email, UserInputDto userDto) {  // ← Changed to UserCreateDto
    User user = userRepository.findByEmailId(email)
            .orElseThrow(() -> new UserException("User not found", HttpStatus.NOT_FOUND));
    
    if (user.isActive()) {
        logger.warn("User reactivation failed: user with email={} is already active", email);
        throw new UserException("User is already active", HttpStatus.BAD_REQUEST);
    }
    
    user.setActive(true);
    // Manually set all fields from UserCreateDto
    user.setPhoneNumber(userDto.getPhoneNumber());
    user.setDob(userDto.getDob());
    user.setRole(UserRole.valueOf(userDto.getRole().toUpperCase()));
    user.setPassword(passwordEncoder.encode(userDto.getPassword()));
    
    logger.info("User with email={} reactivated successfully", email);
    return userMapper.toResponseDto(userRepository.save(user));
}

    // Optional: wrapper method that decides which one to call
    public UserResponseDto registerUser(UserInputDto userDto) {
        return userRepository.findByEmailId(userDto.getEmailId())
                .map(u -> reactivateUser(u.getEmailId(), userDto))
                .orElseGet(() -> createUser(userDto));
    }


    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserResponseDto> userResponseDtos=users
        .stream()
        .map(user -> userMapper.toResponseDto(user)).toList();
        return Optional.of(userResponseDtos)
        .filter(list -> !list.isEmpty())
        .orElseGet(() -> {
            logger.warn("No users found in the database");
            throw new UserException("No users found", HttpStatus.NOT_FOUND);
        });

    }

    @Override
    public void updateUser(Long id, UserUpdateDto user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("User not found with ID: {}", id);
                    throw new UserException("No userExist", HttpStatus.NOT_FOUND);
                });

        userMapper.updateUserFromUpdateDto(user, existingUser);
        if (StringUtils.hasText(user.getPassword())) {
    existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
}
        userRepository.save(existingUser);

    }

    @Override
    public void deleteUser(Long id) {
       
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            logger.warn("Delete user failed: user with ID={} not found", id);
            throw new UserException("User not found", HttpStatus.NOT_FOUND);
        }
    }

  

}
