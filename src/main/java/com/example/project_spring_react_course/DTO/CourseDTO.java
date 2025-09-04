package com.example.project_spring_react_course.DTO;

import java.util.List;

public class CourseDTO {
    private Long id;
    private String courseName;
    private String instructor;
    private Long userId; 
    private Long courseId; 
    private List<Long> userIds;

    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public List<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Long> userIds) {
        this.userIds = userIds;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCourseId() {
        return courseId;
    }

   public void setCourseId(Long courseId){
        this.courseId = courseId;
    }
}
