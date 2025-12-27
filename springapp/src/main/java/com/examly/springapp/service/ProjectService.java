package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepo projectRepo;

    public Project addProject(Project p) {
        return projectRepo.save(p);
    }

    public List<Project> getAllProjects() {
        return projectRepo.findAll();
    }

    public Project getProjectById(Long id) {
        return projectRepo.findById(id).orElse(null);
    }

    public Project updateProject(Long id, Project p) {
        Project existing = projectRepo.findById(id).orElse(null);
        existing.setProjectName(p.getProjectName());
        existing.setDescription(p.getDescription());
        existing.setStatus(p.getStatus());
        return projectRepo.save(existing);
    }

    public List<Project> getProjectsByStatus(String status) {
        return projectRepo.findByStatus(status);
    }
}
