package com.example.tourapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.tourapp.entity.User;
import com.example.tourapp.dto.UserRequestDTO;
import com.example.tourapp.dto.UserResponseDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequestDTO dto);

    @Mapping(target = "role", source = "role")
    UserResponseDTO toResponse(User user);
}
