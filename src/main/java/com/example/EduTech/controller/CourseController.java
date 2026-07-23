package com.example.EduTech.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.EduTech.controller.request.CourseRequest;
import com.example.EduTech.controller.response.CourseResponse;
import com.example.EduTech.entity.Course;
import com.example.EduTech.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Add Course
    @PostMapping("/add")
    public CourseResponse addCourse(@RequestBody CourseRequest request) {
        return courseService.addCourse(request);
    }

    // Get All Courses
    @GetMapping("/all")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Get Course By Id
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Integer id) {
        return courseService.getCourseById(id);
    }

    // Update Course
    @PutMapping("/update/{id}")
    public Course updateCourse(@PathVariable Integer id,
                               @RequestBody CourseRequest request) {
        return courseService.updateCourse(id, request);
    }

    // Delete Course
    @DeleteMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Integer id) {
        return courseService.deleteCourse(id);
    }
}
