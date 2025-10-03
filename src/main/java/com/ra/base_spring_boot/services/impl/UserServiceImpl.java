package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.repository.IUserRepository;
import com.ra.base_spring_boot.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new HttpNotFound("User not found"));
    }

    @Override
    public Page<User> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page > 0 ? page - 1 : 0, size);
        return userRepository.findAll(pageable);
    }

    @Override
    public void addUser(UserRequest userRequest) {
        if (userRepository.findByUsername(userRequest.getUsername()).isPresent()) {
            throw new HttpConflict("Username already exists");
        }

        User user = User.builder()
                .username(userRequest.getUsername())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .status(true)
                .build();
        userRepository.save(user);
    }

    @Override
    public void updateUser(Long id, UserRequest userRequest) {
        User existingUser = findById(id);
        if (!existingUser.getUsername().equals(userRequest.getUsername())
                && userRepository.existsByUsername(userRequest.getUsername())) {
            throw new HttpConflict("Username already exists");
        }
        existingUser.setUsername(userRequest.getUsername());
        existingUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        User existingUser = findById(id);
        userRepository.delete(existingUser);
    }

    @Override
    public void changeStatus(Long id, Boolean status) {
        User existingUser = findById(id);
        existingUser.setStatus(status);
        userRepository.save(existingUser);
    }
}
