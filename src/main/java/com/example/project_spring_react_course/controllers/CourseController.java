package com.example.project_spring_react_course.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.project_spring_react_course.DTO.CourseDTO;
import com.example.project_spring_react_course.DTO.TakeCourseDTO;
import com.example.project_spring_react_course.service.CourseService;

import java.util.List;



@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "*")
public class CourseController {

    @Autowired
    private CourseService courseService;

   
    @PostMapping("/add")
    public CourseDTO addCourse(@RequestBody CourseDTO courseDTO) {
        return courseService.addCourse(courseDTO);
    }

    
    @GetMapping("/all")
    public List<CourseDTO> getAllCourses() {
        return courseService.getAllCourses();
    }
   

    @PostMapping("/take")
    public CourseDTO takeCourse(@RequestBody TakeCourseDTO request) {
        return courseService.registerUserToCourse(request.getCourseId(), request.getUserId());
    }

    

    
    @GetMapping("/{id}")
    public CourseDTO getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

   
    @PutMapping("/update/{id}")
    public CourseDTO updateCourse(@PathVariable Long id, @RequestBody CourseDTO courseDTO) {
        return courseService.updateCourse(id, courseDTO);
    }

    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok("Course deleted successfully");
    }

    
    @GetMapping("/search")
    public List<CourseDTO> searchCourses(@RequestParam String keyword) {
        return courseService.searchCourses(keyword);
    }

   
    @GetMapping("/filter")
    public List<CourseDTO> filterByInstructor(@RequestParam String instructor) {
        return courseService.filterCoursesByInstructor(instructor);
    }

    @GetMapping("/sort")
    public List<CourseDTO> sortCoursesByName() {
        return courseService.sortCoursesByName();
    }
}
