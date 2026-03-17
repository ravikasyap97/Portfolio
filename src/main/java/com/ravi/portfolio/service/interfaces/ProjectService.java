package com.ravi.portfolio.service.interfaces;

import java.util.List;

import com.ravi.portfolio.entity.Project;

public interface ProjectService {
    List<Project> getAllProjects();

    Project findById(Integer id);

    Project save(Project project);

    void deleteById(Integer id);
}
