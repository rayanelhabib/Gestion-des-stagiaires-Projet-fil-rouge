package com.example.server.repository;

import com.example.server.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {
    List<Role> findByOrganization_Id(Long organizationId);
}
