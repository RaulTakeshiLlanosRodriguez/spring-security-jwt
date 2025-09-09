package com.ejemplo.security_jwt.mapper;

import com.ejemplo.security_jwt.model.dto.UserLoginResponseDto;
import com.ejemplo.security_jwt.model.dto.UserRegisterRequestDto;
import com.ejemplo.security_jwt.model.dto.UserRegisterResponseDto;
import com.ejemplo.security_jwt.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    User toEntity(UserRegisterRequestDto dto);

    // Entity -> DTO (respuesta de register)
    @Mapping(target = "role", expression = "java(user.getRole().name())")
    UserRegisterResponseDto userToUserRegisterResponseDto(User user);
}
