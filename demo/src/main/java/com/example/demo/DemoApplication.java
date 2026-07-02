package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class DemoApplication {

    @Autowired
    private UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // GET - Hello World
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World! Welcome to Spring Boot with PostgreSQL!";
    }

    // GET - Hello with name
    @GetMapping("/hello/{name}")
    public String sayHelloToName(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    // POST - Create user
    @PostMapping("/users")
    public UserEntity createUser(@RequestBody UserEntity user) {
        return userService.createUser(user);
    }

    // POST - Create multiple users (Bulk insert)
    @PostMapping("/users/bulk")
    public List<UserEntity> createMultipleUsers(@RequestBody List<UserEntity> users) {
        return userService.createMultipleUsers(users);
    }

    // GET - Get all users
    @GetMapping("/users")
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    // GET - Get user by ID
    @GetMapping("/users/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // GET - Get user by email
    @GetMapping("/users/email/{email}")
    public UserEntity getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // GET - Search users by name
    @GetMapping("/users/search")
    public List<UserEntity> searchUsersByName(@RequestParam String name) {
        return userService.getUsersByName(name);
    }

    // GET - Users older than age
    @GetMapping("/users/age/{age}")
    public List<UserEntity> getUsersOlderThan(@PathVariable int age) {
        return userService.getUsersOlderThan(age);
    }

    // PUT - Update user
    @PutMapping("/users/{id}")
    public UserEntity updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
        return userService.updateUser(id, user);
    }

    // DELETE - Delete user by ID
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully with id: " + id;
    }

    // DELETE - Delete user by email
    @DeleteMapping("/users/email/{email}")
    public String deleteUserByEmail(@PathVariable String email) {
        userService.deleteUserByEmail(email);
        return "User deleted successfully with email: " + email;
    }

    // GET - Count users
    @GetMapping("/users/count")
    public long countUsers() {
        return userService.countUsers();
    }
}