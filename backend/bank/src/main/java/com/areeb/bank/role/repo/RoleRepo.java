package com.areeb.bank.role.repo;

import com.areeb.bank.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface RoleRepo extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);

    @Query(value = """
            SELECT r.* FROM roles r
            JOIN users_roles ur ON ur.role_id = r.id
            WHERE ur.user_id = :userId
            """, nativeQuery = true)
    List<Role> findByUserId(@Param("userId") Long userId);

    @Transactional
    @Modifying
    @Query(value = """
            INSERT INTO users_roles (user_id, role_id)
            VALUES (:userId, :roleId)
            ON CONFLICT (user_id, role_id) DO NOTHING
            """, nativeQuery = true)
    int assignRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    @Transactional
    @Modifying
    @Query(value = """
            DELETE FROM users_roles
            WHERE user_id = :userId AND role_id = :roleId
            """, nativeQuery = true)
    int removeRole(@Param("userId") Long userId, @Param("roleId") Long roleId);
}
