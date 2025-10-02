package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.IUserRepository;
import com.ra.base_spring_boot.security.principle.MyUserDetails;
import com.ra.base_spring_boot.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements IUserService {
    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("Can't find User with id: " + id));
    }

    public void findByUsername(String username) {
        userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Can't find User with username: " + username));
    }

    public User create(User user) {
        findByUsername(user.getUsername());
        user.setCreatedBy(findById(user.getCreatedBy().getId()));
        user.setCreatedDate(LocalDateTime.now());
        return userRepository.save(user);
    }

    public Page<User> findAll(int page, int size) {
        return userRepository.findAll(PageRequest.of(page, size));
    }

    public User update(User user, Long id) {
        User userUpdate = findById(id);
        userUpdate.setRoles(user.getRoles());
        userUpdate.setPassword(passwordEncoder.encode(user.getPassword()));
        userUpdate.setUpdatedBy(findById(user.getUpdatedBy().getId()));
        userUpdate.setUpdatedDate(LocalDateTime.now());
        return userRepository.save(user);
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

}
