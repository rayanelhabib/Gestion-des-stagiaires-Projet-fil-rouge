package com.example.server.controllers;

import com.example.server.entities.Role;
import com.example.server.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
@RequestMapping("role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping("")
    public List<Role> getAllRole(@RequestParam(required = false) Long organizationId) {
        if (organizationId != null) {
            return roleService.getByOrganization(organizationId);
        }
        return roleService.getAll();
    }

    @GetMapping("/{id}")
    public Role getRoleByID(@PathVariable Long id) {
        return roleService.getById(id);
    }

    @PostMapping("")
    public Role postRole(@RequestBody Role role) {
        return roleService.save(role);
    }

    @DeleteMapping("/{id}")
    public void deleteRole(@PathVariable Long id) {
        roleService.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Role> updateRole(@PathVariable("id") Long id, @RequestBody Role role) {
        roleService.update(id, role);
        return new ResponseEntity<>(roleService.getById(id), HttpStatus.OK);
    }
}
