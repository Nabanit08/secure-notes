package com.notes.secure_notes.repositories;

import com.notes.secure_notes.models.AppRole;
import com.notes.secure_notes.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByRoleName(AppRole appRole);
}
