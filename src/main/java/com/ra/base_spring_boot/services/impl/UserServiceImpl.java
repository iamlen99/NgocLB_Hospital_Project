package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.repository.RoleRepository;
import com.ra.base_spring_boot.repository.UserRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.security.principle.MyUserDetails;
import com.ra.base_spring_boot.services.UserService;
import com.ra.base_spring_boot.services.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new HttpNotFound("Can't find User with id: " + id));
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new HttpNotFound("Can't find User with username: " + username));
    }

    public User create(UserRequest userRequest) {
        if (findByUsername(userRequest.getUsername()) != null) {
            throw new HttpConflict("Username already exists");
        }
        User newUser = User.builder()
                .username(userRequest.getUsername())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .status(true)
                .build();
        return userRepository.save(newUser);
    }

    public Page<UserRequest> findAll(int page, int size) {
        return userRepository.findAll(PageRequest.of(page, size))
                .map(u -> new UserRequest(
                        u.getUsername(),
                        u.getPassword(),
                        u.getStatus()
                ))
                ;
    }

    public User update(UserRequest userRequest, Long id) {
        User userUpdate = findById(id);
        userUpdate.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userUpdate.setStatus(userRequest.getStatus());
        return userRepository.save(userUpdate);
    }

    public void delete(Long id) {
        if (userRepository.findById(id).isPresent()) {
            userRepository.deleteById(id);
        }
    }

    public MyUserDetails getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return null;
        }
        return (MyUserDetails) authentication.getPrincipal();
    }

    public User updateStatus(Long id, Boolean status) {
        User user = findById(id);
        user.setStatus(status);
        return userRepository.save(user);
    }

    public List<User> findAllByIds(List<Long> ids) {
        return userRepository.findAllById(ids);
    }
}
