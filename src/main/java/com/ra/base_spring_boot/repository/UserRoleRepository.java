package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.model.Role;
import com.ra.base_spring_boot.model.UserRole;
import com.ra.base_spring_boot.model.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UserRole, Long>
{
    boolean existsById(UserRoleId id);

    @Query("""
                    select ur.permission from UserRole ur
                    where ur.user.id = :userId
                    and ur.role.roleName = :roleName
            """)
    List<String> getPermissions(Long userId, String roleName);

    @Modifying
    @Transactional
    @Query("""
                    delete from UserRole ur
                    where ur.user.id = :userId
                    and ur.role.roleName = :roleName
                    and ur.permission = :permission
            """)
    void removePermission(Long userId, String roleName, String permission);

    Optional<UserRole> findByUser_Id(Long id);

    Optional<UserRole> findByUser_IdAndRole_Id(Long userId, Long roleId);

    UserRole findByUserIdAndRole(Long userId, Role role);

    Optional<UserRole> findByUserIdAndRole_RoleName(Long user_id, String role_roleName);

    UserRole findUserRoleByUser_Id(Long id);

    boolean findUserRoleByRoleId(Long roleId);

    boolean existsByRoleId(Long roleId);

    boolean existsByRoleRoleName(String roleRoleName);

    boolean existsByUserIdAndRoleRoleName(Long userId, String roleRoleName);
}
