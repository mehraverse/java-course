package com.in28minutes.learn_spring_boot.courses.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.in28minutes.learn_spring_boot.courses.beans.Course;

@RestController
public class CourseController {

    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return Arrays.asList(new Course(1, "micorserver", "author"), new Course(2, "micorserver", "author"));
    }

    @GetMapping("/courses/1")
    public Course getAllCoursesDetails() {
        return new Course(1, "abc", "author");
    }
}
