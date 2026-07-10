package com.dd.userservice.controller;

import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
import com.dd.userservice.dto.UserUpdateDto;
import com.dd.userservice.entity.User;
import com.dd.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/v1/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/adduser")
    public ResponseEntity<UserResponseDto> addNewuser(@Valid @RequestBody UserInputDto userInputDtos) {
        UserResponseDto user = userService.registerUser(userInputDtos);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("/getallusers")
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        List<UserResponseDto> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/deleteuser/{id}")
    public ResponseEntity<String> deleteUsers(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @PutMapping("/updateuser/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserUpdateDto dto, @PathVariable Long id){
        userService.updateUser(id,dto);
        return ResponseEntity.ok("The user has been updated successfully ");
    }






}
