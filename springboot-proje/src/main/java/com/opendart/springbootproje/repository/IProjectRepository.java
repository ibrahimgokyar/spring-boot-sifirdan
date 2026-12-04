package com.opendart.springbootproje.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.opendart.springbootproje.entity.Project;

// Bölüm 39: Tek satırlık interface ile save, findAll, findById, deleteById...
// Bölüm 42: Bu interface'in somut sınıfını Spring çalışma anında proxy olarak üretir.
public interface IProjectRepository extends JpaRepository<Project, Long> {
}
