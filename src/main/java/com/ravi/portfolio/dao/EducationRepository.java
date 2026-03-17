package com.ravi.portfolio.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ravi.portfolio.entity.Education;

@Repository
public interface EducationRepository extends JpaRepository<Education, Integer> {
}
