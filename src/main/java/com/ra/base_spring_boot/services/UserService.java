package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.model.User;
import org.springframework.data.domain.Page;

public interface UserService {
    User findById(Long id);

    Page<User> getAllUsers(int page, int size);

    void addUser(UserRequest userRequest);

    void updateUser(Long id, UserRequest userRequest);

    void deleteUser(Long id);

    void changeStatus(Long id, Boolean status);
}
