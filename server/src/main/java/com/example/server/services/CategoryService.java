package com.example.server.services;

import com.example.server.entities.Category;
import com.example.server.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService implements Services_Dao<Category> {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getall() {
        return categoryRepository.findAll();
    }

    public List<Category> getByOrganization(Long organizationId) {
        return categoryRepository.findByOrganization_Id(organizationId);
    }

    @Override
    public Category getById(Long type) {
        return categoryRepository.findById(type).orElse(null);
    }

    @Override
    public Category save(Category type) {
        return categoryRepository.save(type);
    }

    @Override
    public void update(Long type3, Category type1) {
        Category category = categoryRepository.findById(type3).orElse(null);
        if(category != null) {
            category.setName(type1.getName());
            category.setDescription(type1.getDescription());
            categoryRepository.save(category);
        }
    }

    @Override
    public void delete(Long type) {
        categoryRepository.deleteById(type);
    }
}
