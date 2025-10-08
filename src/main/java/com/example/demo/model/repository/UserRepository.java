package com.example.demo.model.repository;

import com.example.demo.model.entities.User;
import com.example.demo.model.entities.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "SELECT * FROM users WHERE login = :login", nativeQuery = true)
    Optional<User> findByLogin(@Param("login") String login);

    @Query(value = "SELECT * FROM users WHERE role = :role", nativeQuery = true)
    List<User> findByRole(@Param("role") String role);

    @Query(value = "SELECT * FROM users WHERE id = :id", nativeQuery = true)
    Optional<User> findById(@Param("id") Long id);

    @Query(value = "SELECT * FROM users", nativeQuery = true)
    List<User> findAll();

    @Query(value = "INSERT INTO users (login, name, password, role) VALUES (:login, :name, :password, :role) RETURNING *", nativeQuery = true)
    User save(@Param("login") String login, @Param("name") String name, @Param("password") String password, @Param("role") String role);

    @Query(value = "DELETE FROM users WHERE id = :id RETURNING *", nativeQuery = true)
    void deleteById(@Param("id") Long id);

    @Query(value = "UPDATE users SET login = :login, name = :name, password = :password, role = :role WHERE id = :id RETURNING *", nativeQuery = true)
    User update(@Param("id") Long id, @Param("login") String login, @Param("name") String name, @Param("password") String password, @Param("role") String role);

}