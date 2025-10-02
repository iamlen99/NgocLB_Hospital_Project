package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.security.principle.MyUserDetails;
import org.springframework.data.domain.Page;

public interface IUserService {
    User findById(Long id);
    User create(User user);
    Page<User> findAll(int page, int size);
    void findByUsername(String username);
    User update(User user, Long id);
    void delete(Long id);
    MyUserDetails getAuthenticatedUser();
    User updateStatus(Long id, Boolean status);
}
