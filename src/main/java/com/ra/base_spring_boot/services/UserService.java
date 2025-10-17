package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.dto.resp.UserResponse;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.security.principle.MyUserDetails;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    User findById(Long id);
    User create(UserRequest userRequest);
    Page<UserResponse> findAll(int page, int size);
    User findByUsername(String username);
    User update(UserRequest userRequest, Long id);
    void delete(Long id);
    MyUserDetails getAuthenticatedUser();
    User updateStatus(Long id, Boolean status);
    List<User> findAllByIds(List<Long> ids);
}
