package com.example.server.services;

import com.example.server.entities.Organization;
import com.example.server.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationService {

    @Autowired
    private OrganizationRepository organizationRepository;

    public List<Organization> getAll() {
        return organizationRepository.findAll();
    }

    public Organization getById(Long id) {
        return organizationRepository.findById(id).orElse(null);
    }

    public Organization save(Organization organization) {
        return organizationRepository.save(organization);
    }

    public void delete(Long id) {
        organizationRepository.deleteById(id);
    }

    public void update(Long id, Organization newOrganization) {
        organizationRepository.findById(id).ifPresent(org -> {
            org.setName(newOrganization.getName());
            org.setDomain(newOrganization.getDomain());
            organizationRepository.save(org);
        });
    }
}
