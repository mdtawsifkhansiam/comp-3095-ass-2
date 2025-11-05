package com.example.wellness.service;

import com.example.wellness.model.Resource;
import com.example.wellness.repository.ResourceRepository;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {
    private final ResourceRepository repository;

    public ResourceService(ResourceRepository repository) {
        this.repository = repository;
    }

    @Cacheable("resources")
    public List<Resource> getAllResources() {
        return repository.findAll();
    }

    @Cacheable(value = "resourcesByCategory", key = "#category")
    public List<Resource> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    @Cacheable(value = "resourcesByKeyword", key = "#keyword")
    public List<Resource> searchByKeyword(String keyword) {
        return repository.findByTitleContainingIgnoreCase(keyword);
    }

    @CacheEvict(value = {"resources", "resourcesByCategory", "resourcesByKeyword"}, allEntries = true)
    public Resource create(Resource resource) {
        return repository.save(resource);
    }

    @CachePut(value = "resources", key = "#resource.resourceId")
    public Resource update(Resource resource) {
        return repository.save(resource);
    }

    @CacheEvict(value = {"resources", "resourcesByCategory", "resourcesByKeyword"}, allEntries = true)
    public void delete(Long id) {
        repository.deleteById(id);
    }
}