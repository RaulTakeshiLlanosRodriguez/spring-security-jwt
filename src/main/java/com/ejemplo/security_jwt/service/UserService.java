package com.ejemplo.security_jwt.service;

import com.ejemplo.security_jwt.model.entity.User;

public interface UserService {

    User save(User user);
    User findByUsername(String username);
}
