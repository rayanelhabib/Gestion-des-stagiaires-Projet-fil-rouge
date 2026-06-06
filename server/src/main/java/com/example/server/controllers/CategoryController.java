package com.example.server.controllers;

import com.example.server.entities.Category;
import com.example.server.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
@RequestMapping("category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public List<Category> getAllCategory(@RequestParam(required = false) Long organizationId) {
        if (organizationId != null) {
            return categoryService.getByOrganization(organizationId);
        }
        return categoryService.getall();
    }

    @GetMapping("/{id}")
    public Category getCategoryByID(@PathVariable Long id) {
        return categoryService.getById(id);
    }

    @PostMapping("")
    public Category postCategory(@RequestBody Category category) {
        return categoryService.save(category);
    }

    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryService.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable("id") Long id, @RequestBody Category category) {
        categoryService.update(id, category);
        return new ResponseEntity<>(categoryService.getById(id), HttpStatus.OK);
    }
}
