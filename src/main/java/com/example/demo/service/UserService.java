package com.example.demo.service;

import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entities.User;
import com.example.demo.model.entities.UserRole;
import com.example.demo.model.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserDTO createUser(UserDTO userDTO) {
        if (userRepository.findByLogin(userDTO.getLogin()).isPresent()) {
            throw new IllegalArgumentException("User with login " + userDTO.getLogin() + " already exists");
        }

        String password = userDTO.getPassword() ;

        User user = userRepository.save(
                userDTO.getLogin(),
                userDTO.getName(),
                passwordEncoder.encode(password),
                userDTO.getRole() != null ? userDTO.getRole().name() : UserRole.USER.name()
        );

        return mapToDTO(user, false);
    }

    @Transactional(readOnly = true)
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with id " + id + " not found"));
        return mapToDTO(user, false);
    }

    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> mapToDTO(user, false))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserDTO getUserByLogin(String login) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new EntityNotFoundException("User with login " + login + " not found"));
        return mapToDTO(user, true); // Включаем пароль для аутентификации
    }

    @Transactional(readOnly = true)
    public List<UserDTO> getUsersByRole(UserRole role) {
        return userRepository.findByRole(role.name()).stream()
                .map(user -> mapToDTO(user, false))
                .collect(Collectors.toList());
    }

    @Transactional
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User with id " + id + " not found"));

        if (!user.getLogin().equals(userDTO.getLogin()) && userRepository.findByLogin(userDTO.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Login " + userDTO.getLogin() + " is already taken");
        }

        user.setLogin(userDTO.getLogin());
        user.setName(userDTO.getName());
        if (userDTO.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        if (userDTO.getRole() != null) {
            user.setRole(userDTO.getRole());
        }
        user = userRepository.save(user);
        return mapToDTO(user, false);
    }

    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new EntityNotFoundException("User with id " + id + " not found");
        }
        userRepository.deleteById(id);
    }

    private UserDTO mapToDTO(User user, boolean includePassword) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setLogin(user.getLogin());
        dto.setName(user.getName());
        dto.setRole(user.getRole());
        if (includePassword) {
            dto.setPassword(user.getPassword());
        }
        return dto;
    }
}