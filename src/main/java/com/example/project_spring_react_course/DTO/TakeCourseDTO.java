package com.example.project_spring_react_course.DTO;



public class TakeCourseDTO {
    private Long userId;
    private Long courseId;

   
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }
}
