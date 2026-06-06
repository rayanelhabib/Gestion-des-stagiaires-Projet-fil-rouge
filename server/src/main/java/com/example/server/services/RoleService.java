package com.example.server.services;

import com.example.server.entities.Role;
import com.example.server.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public List<Role> getAll() {
        return roleRepository.findAll();
    }

    public List<Role> getByOrganization(Long organizationId) {
        return roleRepository.findByOrganization_Id(organizationId);
    }

    public Role getById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    public Role save(Role role) {
        return roleRepository.save(role);
    }

    public void delete(Long id) {
        roleRepository.deleteById(id);
    }

    public void update(Long id, Role newRole) {
        roleRepository.findById(id).ifPresent(role -> {
            role.setName(newRole.getName());
            role.setPermissions(newRole.getPermissions());
            roleRepository.save(role);
        });
    }
}
