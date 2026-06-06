package com.example.server.controllers;

import com.example.server.entities.Organization;
import com.example.server.services.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
@RequestMapping("organization")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @GetMapping("")
    public List<Organization> getAllOrganization() {
        return organizationService.getAll();
    }

    @GetMapping("/{id}")
    public Organization getOrganizationByID(@PathVariable Long id) {
        return organizationService.getById(id);
    }

    @PostMapping("")
    public Organization postOrganization(@RequestBody Organization organization) {
        return organizationService.save(organization);
    }

    @DeleteMapping("/{id}")
    public void deleteOrganization(@PathVariable Long id) {
        organizationService.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Organization> updateOrganization(@PathVariable("id") Long id, @RequestBody Organization organization) {
        organizationService.update(id, organization);
        return new ResponseEntity<>(organizationService.getById(id), HttpStatus.OK);
    }
}
