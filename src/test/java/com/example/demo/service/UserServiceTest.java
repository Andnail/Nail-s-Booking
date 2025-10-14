package com.example.demo.service;

import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entities.User;
import com.example.demo.model.entities.UserRole;
import com.example.demo.model.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void createUserAlreadyExitsFailTest() {
        UserDTO userDTO = new UserDTO();
        userDTO.setLogin("test");
        userDTO.setName("test");
        userDTO.setPassword("test");
        userDTO.setRole(UserRole.USER);

        when(userRepository.findByLogin(userDTO.getLogin())).thenReturn(Optional.of(new User()));
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> userService.createUser(userDTO));
        String expected = "User with login " + userDTO.getLogin() + " already exists";

        assertEquals(expected, thrown.getMessage());

    }

    @Test
    void createUserSucceedTest(){
        UserDTO userDTO = new UserDTO();
        userDTO.setLogin("testLogin");
        userDTO.setName("testName");
        userDTO.setPassword("testPassword");
        userDTO.setRole(UserRole.USER);

        when(userRepository.findByLogin(userDTO.getLogin())).thenReturn(Optional.empty());
        String password = "encoded_password";
        when(passwordEncoder.encode(userDTO.getPassword())).thenReturn(password);

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setName(userDTO.getName());
        savedUser.setLogin(userDTO.getLogin());
        savedUser.setPassword(password);
        savedUser.setRole(UserRole.USER);

        when(userRepository.save(anyString(), anyString(), anyString(), anyString())).thenReturn(savedUser);
        UserDTO result = userService.createUser(userDTO);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("testLogin", result.getLogin());
        assertEquals("testName", result.getName());
        assertEquals(UserRole.USER, result.getRole());
        assertNull(result.getPassword());
    }

    @Test
    void getUserById() {
    }

    @Test
    void updateUser() {
    }
}