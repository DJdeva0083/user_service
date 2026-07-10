package com.dd.userservice.mapper;


import com.dd.userservice.dto.UserInputDto;
import com.dd.userservice.dto.UserResponseDto;
import com.dd.userservice.dto.UserUpdateDto;
import com.dd.userservice.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(target = "userId", ignore = true)  // Auto-generated
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "role", expression = "java(com.dd.userservice.entity.UserRole.valueOf(dto.getRole().toUpperCase()))")
    User toEntity(UserInputDto dto);  // Changed from UserInputDto

    // Entity → Response DTO (MapStruct auto-maps matching field names)
    UserResponseDto toResponseDto(User user);

    // Partial updates
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "userId", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromUpdateDto(UserUpdateDto dto, @MappingTarget User entity);
}
