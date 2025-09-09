package com.ejemplo.security_jwt.service;

import com.ejemplo.security_jwt.exception.ConflictException;
import com.ejemplo.security_jwt.model.entity.Role;
import com.ejemplo.security_jwt.model.entity.User;
import com.ejemplo.security_jwt.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User save(User user) {
        if(userRepository.existsByUsernameIgnoreCase(user.getUsername())){
            throw new ConflictException("email ya existe");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(user.getRole() == null ? Role.ROLE_USER : user.getRole());
        return userRepository.save(user);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
