package com.opendart.springbootproje.service;

import java.util.List;

import com.opendart.springbootproje.entity.Project;

// Bölüm 45: Service katmanı sözleşmesi. Controller yalnızca bu interface'i bilir.
public interface IProjectService {

    List<Project> getAll();

    Project getById(Long id);

    Project save(Project project);
}
