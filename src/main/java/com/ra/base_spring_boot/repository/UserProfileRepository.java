package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
}
