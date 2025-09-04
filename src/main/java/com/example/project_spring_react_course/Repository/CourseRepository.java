package com.example.project_spring_react_course.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project_spring_react_course.entity.Course;


public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCourseNameContainingIgnoreCase(String keyword);
    List<Course> findByInstructorContainingIgnoreCase(String instructor);
    List<Course> findAllByOrderByCourseNameAsc();
}
