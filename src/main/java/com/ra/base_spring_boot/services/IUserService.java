package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.security.principle.MyUserDetails;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IUserService {
    User findById(Long id);
    User create(User user, Long roleId);
    Page<UserRequest> findAll(int page, int size);
    void findByUsername(String username);
    User update(User user, Long id, Long roleId);
    void delete(Long id);
    MyUserDetails getAuthenticatedUser();
    User updateStatus(Long id, Boolean status);
    List<User> findAllByIds(List<Long> ids);
}
