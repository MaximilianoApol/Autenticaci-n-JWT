package com.example.marketing.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.marketing.model.Role;


public interface RoleRepository extends JpaRepository<Role, Integer> {
	Optional<Role> findByRoleName(String roleName);
}
