package com.example.server.repository;

import com.example.server.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByOrganization_Id(Long organizationId);
}
