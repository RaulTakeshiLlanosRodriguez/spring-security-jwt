package com.ejemplo.security_jwt.repository;

import com.ejemplo.security_jwt.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    boolean existsByUsernameIgnoreCase(String username);
}
