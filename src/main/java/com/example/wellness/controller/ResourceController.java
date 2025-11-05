package com.example.wellness.controller;

import com.example.wellness.model.Resource;
import com.example.wellness.service.ResourceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {
    private final ResourceService service;

    public ResourceController(ResourceService service) {
        this.service = service;
    }

    @GetMapping
    public List<Resource> getAll() {
        return service.getAllResources();
    }

    @GetMapping("/category/{category}")
    public List<Resource> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/search")
    public List<Resource> search(@RequestParam String keyword) {
        return service.searchByKeyword(keyword);
    }

    @PostMapping
    public Resource create(@RequestBody Resource resource) {
        return service.create(resource);
    }

    @PutMapping("/{id}")
    public Resource update(@PathVariable Long id, @RequestBody Resource resource) {
        resource.setResourceId(id);
        return service.update(resource);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}