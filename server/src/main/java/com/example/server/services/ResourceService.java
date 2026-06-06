package com.example.server.services;

import com.example.server.entities.Resource;
import com.example.server.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService implements Services_Dao<Resource> {

    @Autowired
    private ResourceRepository resourceRepository;

    @Override
    public List<Resource> getall() {
        return resourceRepository.findAll();
    }

    public List<Resource> getByOrganization(Long organizationId) {
        return resourceRepository.findByOrganization_Id(organizationId);
    }

    @Override
    public Resource getById(Long type) {
        return resourceRepository.findById(type).orElse(null);
    }

    @Override
    public Resource save(Resource type) {
        return resourceRepository.save(type);
    }

    @Override
    public void update(Long type3, Resource type1) {
        Resource resource = resourceRepository.findById(type3).orElse(null);
        if(resource != null) {
            resource.setName(type1.getName());
            resource.setPhotoUrl(type1.getPhotoUrl());
            resource.setCategory(type1.getCategory());
            resource.setCustomData(type1.getCustomData());
            resourceRepository.save(resource);
        }
    }

    @Override
    public void delete(Long type) {
        resourceRepository.deleteById(type);
    }
}
