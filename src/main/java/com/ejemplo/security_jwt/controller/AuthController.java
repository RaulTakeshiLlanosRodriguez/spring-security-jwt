package com.ejemplo.security_jwt.controller;

import com.ejemplo.security_jwt.config.JwtTokenService;
import com.ejemplo.security_jwt.mapper.UserMapper;
import com.ejemplo.security_jwt.model.dto.UserLoginRequestDto;
import com.ejemplo.security_jwt.model.dto.UserLoginResponseDto;
import com.ejemplo.security_jwt.model.dto.UserRegisterRequestDto;
import com.ejemplo.security_jwt.model.dto.UserRegisterResponseDto;
import com.ejemplo.security_jwt.service.UserDetailsServiceImpl;
import com.ejemplo.security_jwt.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final UserDetailsServiceImpl userDetailsService;
    private final JwtTokenService jwtTokenService;
    private final AuthenticationManager authenticationManager;

    public AuthController(UserService userService, UserDetailsServiceImpl userDetailsService, JwtTokenService jwtTokenService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.userDetailsService = userDetailsService;
        this.jwtTokenService = jwtTokenService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@Valid @RequestBody UserRegisterRequestDto userRegisterRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.INSTANCE.userToUserRegisterResponseDto(userService.save(UserMapper.INSTANCE.toEntity(userRegisterRequestDto))));
    }

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponseDto> login(@Valid @RequestBody UserLoginRequestDto userLoginRequestDto){
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userLoginRequestDto.getUsername(), userLoginRequestDto.getPassword()));
        UserDetails userDetails = userDetailsService.loadUserByUsername(userLoginRequestDto.getUsername());
        String token = jwtTokenService.generateToken(userDetails.getUsername(), userDetails.getAuthorities());

        return ResponseEntity.ok(UserLoginResponseDto.builder()
                        .token(token)
                .build());
    }
}
