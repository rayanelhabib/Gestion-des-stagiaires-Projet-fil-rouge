package com.example.server.controllers;

import com.example.server.entities.Resource;
import com.example.server.services.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
@RequestMapping("resource")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @GetMapping("")
    public List<Resource> getAllResource(@RequestParam(required = false) Long organizationId) {
        if (organizationId != null) {
            return resourceService.getByOrganization(organizationId);
        }
        return resourceService.getall();
    }

    @GetMapping("/{id}")
    public Resource getResourceByID(@PathVariable Long id) {
        return resourceService.getById(id);
    }

    @PostMapping("")
    public Resource postResource(@RequestBody Resource resource) {
        return resourceService.save(resource);
    }

    @DeleteMapping("/{id}")
    public void deleteResource(@PathVariable Long id) {
        resourceService.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resource> updateResource(@PathVariable("id") Long id, @RequestBody Resource resource) {
        resourceService.update(id, resource);
        return new ResponseEntity<>(resourceService.getById(id), HttpStatus.OK);
    }
}
