package com.ra.base_spring_boot.services.impl;

import com.ra.base_spring_boot.dto.req.UserRequest;
import com.ra.base_spring_boot.exception.HttpConflict;
import com.ra.base_spring_boot.exception.HttpNotFound;
import com.ra.base_spring_boot.model.User;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.repository.IRoleRepository;
import com.ra.base_spring_boot.repository.IUserRepository;
import com.ra.base_spring_boot.repository.UserRoleRepository;
import com.ra.base_spring_boot.security.principle.MyUserDetails;
import com.ra.base_spring_boot.services.IUserService;
import com.ra.base_spring_boot.services.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements IUserService {
    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRoleService userRoleService;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Autowired
    private IRoleRepository roleRepository;


    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new HttpNotFound("Can't find User with id: " + id));
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new HttpNotFound("Can't find User with username: " + username));
    }

    public User create(UserRequest userRequest, Long roleId) {
        if(findByUsername(userRequest.getUsername()) != null){
            throw new HttpConflict("Username already exists");
        }
        User newUser = User.builder()
                .username(userRequest.getUsername())
                .password(passwordEncoder.encode(userRequest.getPassword()))
                .status(true)
                .build();
        User userSaved = userRepository.save(newUser);
        if (roleId != null) {
            UserRole newUserRole = new UserRole();
            newUserRole.setUser(userSaved);
            newUserRole.setRole(roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role not found")));
            userRoleRepository.save(newUserRole);
        }
        return userSaved;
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

    public User update(UserRequest userRequest, Long id, Long roleId) {
        User userUpdate = findById(id);
        userUpdate.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userUpdate.setStatus(userRequest.getStatus());
        User userSaved = userRepository.save(userUpdate);
        if (roleId != null) {
            UserRole userRole = userRoleService.findByUserAndRole(userSaved.getId(), roleId);
            if (userRole == null) {
                UserRole newUserRole = new UserRole();
                newUserRole.setUser(userSaved);
                newUserRole.setRole(roleRepository.findById(roleId).orElseThrow(() -> new HttpNotFound("Role not found")));
                userRoleRepository.save(newUserRole);
            } else {
                userRoleRepository.save(userRole);
            }
        }
        return userSaved;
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
