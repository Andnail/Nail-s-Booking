package com.example.demo.model.dto;

import com.example.demo.model.entities.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data
public class UserDTO {
    private Long id;

    @NotBlank
    @Size(min = 3, max = 50)
    private String login;

    @NotBlank
    @Size(min = 1, max = 100)
    private String name;

    private String password; // Для аутентификации, не возвращается в публичных API

    private UserRole role;


}