package com.saraswaticlasses.controller;

import com.saraswaticlasses.model.Course;
import com.saraswaticlasses.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    @Autowired
    private CourseRepository repo;

    // ADD COURSE

    @PostMapping("/addCourse")
    public Course addCourse(
            @RequestBody Course course) {

        return repo.save(course);
    }

    // GET ALL COURSES

    @GetMapping("/allCourses")
    public List<Course> getAllCourses() {

        return repo.findAll();
    }

    // DELETE COURSE

    @DeleteMapping("/deleteCourse/{id}")
    public String deleteCourse(
            @PathVariable Long id) {

        repo.deleteById(id);

        return "Course Deleted";
    }

    // UPDATE COURSE

    @PutMapping("/updateCourse/{id}")
    public Course updateCourse(
            @PathVariable Long id,
            @RequestBody Course updatedCourse) {

        Course course =
        repo.findById(id).orElse(null);

        if(course != null) {

            course.setTitle(
                updatedCourse.getTitle()
            );

            course.setDescription(
                updatedCourse.getDescription()
            );

            course.setSubjects(
                updatedCourse.getSubjects()
            );

            return repo.save(course);
        }

        return null;
    }
}