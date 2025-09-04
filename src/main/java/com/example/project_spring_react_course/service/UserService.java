package com.example.project_spring_react_course.service;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project_spring_react_course.DTO.CourseDTO;
import com.example.project_spring_react_course.DTO.UserCourseDTO;
import com.example.project_spring_react_course.DTO.UserDTO;
import com.example.project_spring_react_course.Repository.CourseRepository;
import com.example.project_spring_react_course.Repository.UserRepository;
import com.example.project_spring_react_course.entity.Course;
import com.example.project_spring_react_course.entity.User;



@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CourseRepository courseRepo;

    public List<UserDTO> getAllUsers() {
        return userRepo.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public User getUsersById(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    public User createUser(UserDTO dto) {
        User u = new User();
        u.setName(dto.getName());
        u.setEmail(dto.getEmail());
        u.setAge(dto.getAge());
        u.setPassword(dto.getPassword());

//        if (dto.getCourseIds() != null && !dto.getCourseIds().isEmpty()) {
//            List<Course> courses = courseRepo.findAllById(dto.getCourseIds());
//            u.setCourses(courses);
//        }

        return userRepo.save(u);
    }

    public User updateUser(Long id, User userDetails) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        User u = getUsersById(id);
        if (u != null) {
            u.setName(userDetails.getName());
            u.setEmail(userDetails.getEmail());
            u.setAge(userDetails.getAge());
            u.setPassword(userDetails.getPassword());
            return userRepo.save(u);
        }
        return null;
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
    public UserDTO convertToDTO(User user) {
        return new UserDTO(user.getId(), user.getName(), user.getEmail(), user.getAge(), user.getPassword());
    }
   

    
    

}
