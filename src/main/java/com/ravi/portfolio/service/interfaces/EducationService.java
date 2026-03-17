package com.ravi.portfolio.service.interfaces;

import java.util.List;

import com.ravi.portfolio.entity.Education;

public interface EducationService {
    List<Education> getAllEducationDetails();

    Education findById(int theId);

    Education save(Education theEducation);

    void deleteById(int theId);
}
