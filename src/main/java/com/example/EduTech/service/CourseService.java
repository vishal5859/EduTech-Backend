package com.example.EduTech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.EduTech.controller.request.CourseRequest;
import com.example.EduTech.controller.response.CourseResponse;
import com.example.EduTech.entity.Course;
import com.example.EduTech.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Add Course
    public CourseResponse addCourse(CourseRequest request) {

        Course course = new Course();
        course.setCourseName(request.getCourseName());
        course.setTrainerName(request.getTrainerName());
        course.setDuration(request.getDuration());
        course.setFees(request.getFees());

        Course savedCourse = courseRepository.save(course);

        return new CourseResponse(
                savedCourse.getCourseId(),
                savedCourse.getCourseName(),
                savedCourse.getTrainerName(),
                savedCourse.getDuration(),
                savedCourse.getFees());
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get Course By Id
    public Course getCourseById(Integer id) {
        return courseRepository.findById(id).orElse(null);
    }

    // Update Course
    public Course updateCourse(Integer id, CourseRequest request) {

        Course course = courseRepository.findById(id).orElse(null);

        if (course != null) {
            course.setCourseName(request.getCourseName());
            course.setTrainerName(request.getTrainerName());
            course.setDuration(request.getDuration());
            course.setFees(request.getFees());

            return courseRepository.save(course);
        }

        return null;
    }

    // Delete Course
    public String deleteCourse(Integer id) {

        Course course = courseRepository.findById(id).orElse(null);

        if (course != null) {
            courseRepository.delete(course);
            return "Course Deleted Successfully";
        }

        return "Course Not Found";
    }
}