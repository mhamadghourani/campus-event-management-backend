package com.moe.campus_event_management.repository;

import com.moe.campus_event_management.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String Email);
    Optional<Users> findByUsername(String username);
}
