package com.dd.userservice.controller;

import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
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

    @DeleteMapping("/deleteusers")
    public ResponseEntity<String> deleteUsers(@RequestBody List<Long> userIds) {
        userService.deleteUser(userIds);
        return ResponseEntity.ok("Users deleted successfully");
    }

    @PutMapping("/updateuser")
    public ResponseEntity<String> updateUser(@RequestBody UserInputDto dto, @PathVariable Long Id){
        userService.updateUser(Id,dto);
        return ResponseEntity.ok("The user has been updated successfully ");
    }






}
