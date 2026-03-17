package com.ravi.portfolio.service.interfaces;

import java.util.List;

import com.ravi.portfolio.entity.Experience;

public interface ExperienceService {
    List<Experience> getAllWorkExperiences();

    Experience findById(Integer id);

    Experience save(Experience workExperience);

    void deleteById(Integer id);
}
