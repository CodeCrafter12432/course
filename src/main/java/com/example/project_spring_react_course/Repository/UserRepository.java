package com.example.project_spring_react_course.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project_spring_react_course.entity.User;



public interface UserRepository extends JpaRepository<User,Long>{
	

}
