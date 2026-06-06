package com.example.server.repository;

import com.example.server.entities.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByOrganization_Id(Long organizationId);
}
