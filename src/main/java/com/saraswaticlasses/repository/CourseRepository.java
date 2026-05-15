package com.saraswaticlasses.repository;

import com.saraswaticlasses.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository
extends JpaRepository<Course, Long> {

}