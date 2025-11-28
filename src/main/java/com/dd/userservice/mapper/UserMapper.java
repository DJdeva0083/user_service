package com.dd.userservice.mapper;


import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
import com.dd.userservice.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "emailId", source = "emailId")
    @Mapping(target = "dob", source = "dob")
    @Mapping(target = "phoneNumber", source = "phoneNumber")
    @Mapping(target = "role", expression = "java(UserRole.valueOf(dto.getRole().toUpperCase()))")
    User toEntity(UserInputDto dto);

    // Convert Entity → Response DTO
    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "emailId", source = "emailId")
    @Mapping(target = "dob", source = "dob")
    @Mapping(target = "phoneNumber", source = "phoneNumber")
    UserResponseDto toResponseDto(User user);

    // For partial updates (e.g., patch requests)
    @Mapping(target = "password", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(UserInputDto dto, @MappingTarget User entity);
}
