package com.dd.userservice.serviceImplementation;

import java.util.*;

import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
import com.dd.userservice.entity.User;
import com.dd.userservice.exception.UserException;
import com.dd.userservice.mapper.UserMapper;
import com.dd.userservice.repositories.UserRepository;
import com.dd.userservice.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class userServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    UserMapper userMapper;
    @Autowired
    PasswordEncoder passwordEncoder;
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);



    public UserResponseDto createUser(UserInputDto userDto)  {

        if (userRepository.findByEmailId(userDto.getEmailId()).isPresent()) {
            throw new UserException("User with this email already exists",null);
        }
        User newUser = userMapper.toEntity(userDto);
        newUser.setActive(true);
        newUser.setPassword(passwordEncoder.encode(userDto.getPassword()));

        return userMapper.toResponseDto(userRepository.save(newUser));

    }

    public UserResponseDto reactivateUser(String email, UserInputDto userDto) {
        User user = userRepository.findByEmailId(email).orElseThrow(() -> new RuntimeException("User not found"));
        if (user.isActive()) {
            throw new RuntimeException("User is already active");
        }
        user.setActive(true);
        userMapper.updateUserFromDto(userDto, user);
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
        List<UserResponseDto> userResponseDtos=users.stream().map(user -> userMapper.toResponseDto(user)).toList();
        return Optional.of(userResponseDtos).filter(list -> !list.isEmpty()).orElseThrow(() -> new UserException("No users found", null));

    }

    @Override
    public void updateUser(Long id, UserInputDto user) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserException("No userExist", null));

        userMapper.updateUserFromDto(user, existingUser);
        if (!user.getPassword().isEmpty()&&user.getPassword()!=null){
        existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userRepository.save(existingUser);

    }

    @Override
    public void deleteUser(List<Long> list) {
        if (list == null || list.isEmpty()) {
            throw new UserException("Please enter user Id's", null);

        }
        List<Long> invalidId = new ArrayList<>();
        list.forEach(id -> {
            if (userRepository.existsById(id)) {
                userRepository.deleteById(id);
            }
        });


    }

}
