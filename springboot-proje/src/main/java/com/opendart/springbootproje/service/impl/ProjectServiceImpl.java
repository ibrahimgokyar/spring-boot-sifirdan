package com.opendart.springbootproje.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.opendart.springbootproje.entity.Project;
import com.opendart.springbootproje.repository.IProjectRepository;
import com.opendart.springbootproje.service.IProjectService;

// Bölüm 45-46: @Service unutulursa uygulama açılırken "bean bulunamadı" hatası verir.
@Service
public class ProjectServiceImpl implements IProjectService {

    private final IProjectRepository projectRepository;

    // Constructor injection: Spring repository nesnesini buraya kendisi verir.
    public ProjectServiceImpl(IProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public List<Project> getAll() {
        return projectRepository.findAll();
    }

    @Override
    public Project getById(Long id) {
        // Bölüm 46: findById Optional döner; kayıt yoksa null veriyoruz.
        return projectRepository.findById(id).orElse(null);
    }

    @Override
    public Project save(Project project) {
        return projectRepository.save(project);
    }
}
