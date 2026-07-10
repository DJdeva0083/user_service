package com.dd.userservice.service;

import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
import com.dd.userservice.dto.UserUpdateDto;
import com.dd.userservice.entity.User;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.Optional;

public interface UserService {

    public UserResponseDto registerUser(UserInputDto userDto);

    public List<UserResponseDto> getAllUsers();

    public void updateUser(Long id, UserUpdateDto user);

    public void deleteUser(Long id);

    UserResponseDto reactivateUser(String email, UserInputDto userDto);

   

}
