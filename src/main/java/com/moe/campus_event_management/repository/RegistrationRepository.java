package com.moe.campus_event_management.repository;

import com.moe.campus_event_management.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
}
