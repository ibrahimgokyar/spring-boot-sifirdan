package com.opendart.springbootproje.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.opendart.springbootproje.entity.Project;
import com.opendart.springbootproje.service.IProjectService;

// Bölüm 40-41: Veritabanını dış dünyaya açan köprü. @RestController dönen nesneyi JSON'a çevirir.
@RestController
public class ProjectController {

    private final IProjectService projectService;

    public ProjectController(IProjectService projectService) {
        this.projectService = projectService;
    }

    // Bölüm 41: Tarayıcıda http://localhost:8080/allprojects
    @GetMapping("/allprojects")
    public List<Project> getAllProjects() {
        return projectService.getAll();
    }

    // Bölüm 46: http://localhost:8080/projects/3
    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> getProjectDetail(@PathVariable Long id) {
        Project p = projectService.getById(id);
        return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    // Bölüm 44: Postman'dan JSON gövdesiyle POST http://localhost:8080/project
    @PostMapping("/project")
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
        try {
            project.setId(null);   // ID veritabanında otomatik artar
            return new ResponseEntity<>(projectService.save(project), HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
