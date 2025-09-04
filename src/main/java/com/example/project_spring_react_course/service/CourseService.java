package com.example.project_spring_react_course.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project_spring_react_course.DTO.CourseDTO;
import com.example.project_spring_react_course.DTO.UserCourseDTO;
import com.example.project_spring_react_course.Exception.CourseNotFoundException;
import com.example.project_spring_react_course.Repository.CourseRepository;
import com.example.project_spring_react_course.Repository.UserRepository;
import com.example.project_spring_react_course.entity.Course;
import com.example.project_spring_react_course.entity.User;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

   
    public CourseDTO addCourse(CourseDTO dto) {
        Course course = convertToEntity(dto);
        return convertToDTO(courseRepository.save(course));
    }

    
    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    
    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with ID: " + id));
        return convertToDTO(course);
    }

    
    public CourseDTO updateCourse(Long id, CourseDTO dto) {
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found with ID: " + id));
        existing.setCourseName(dto.getCourseName());
        existing.setInstructor(dto.getInstructor());
        return convertToDTO(courseRepository.save(existing));
    }

    
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new CourseNotFoundException("Course not found with ID: " + id);
        }
        courseRepository.deleteById(id);
    }

    
    public List<CourseDTO> searchCourses(String keyword) {
        return courseRepository.findByCourseNameContainingIgnoreCase(keyword)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    
    public List<CourseDTO> filterCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructorContainingIgnoreCase(instructor)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    
    public List<CourseDTO> sortCoursesByName() {
        return courseRepository.findAllByOrderByCourseNameAsc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    
    public CourseDTO registerUserToCourse(Long courseId, Long userId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Course not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        course.getUsers().add(user);
        courseRepository.save(course);

        return convertToDTO(course);
    }
    

   
    private CourseDTO convertToDTO(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setInstructor(course.getInstructor());
        dto.setUserIds(course.getUsers().stream().map(User::getId).collect(Collectors.toList()));
        return dto;
    }

    
    private Course convertToEntity(CourseDTO dto) {
        Course course = new Course();
        course.setId(dto.getId());
        course.setCourseName(dto.getCourseName());
        course.setInstructor(dto.getInstructor());
        return course;
    }
    

    
}
