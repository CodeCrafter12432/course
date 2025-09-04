package com.example.project_spring_react_course.Controller;

import com.example.project_spring_react_course.controllers.UserController;
import com.example.project_spring_react_course.entity.User;
import com.example.project_spring_react_course.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    public UserControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetUserById() {
        // Arrange
        Long userId = 1L;
        User mockUser = new User();
        mockUser.setId(userId);
        mockUser.setName("John Doe");
        mockUser.setEmail("john@example.com");
        mockUser.setAge(30);
        mockUser.setPassword("secret");

        when(userService.getUsersById(userId)).thenReturn(mockUser);

      
        User result = userController.getUserById(userId);

       
        assertNotNull(result);
        assertEquals(userId, result.getId());
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
        assertEquals(30, result.getAge());
        assertEquals("secret", result.getPassword());

        verify(userService, times(1)).getUsersById(userId);
    }
}

