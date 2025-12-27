package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // ================= DAY 8 =================

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User savedUser = userService.addUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // ================= DAY 9 (PAGINATION) =================

    @GetMapping("/page/{page}/{size}")
    public Page<User> getUsersWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        return userService.getUsersWithPagination(page, size);
    }

    // ================= DAY 12 =================

    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
        List<User> users = userService.getUsersByRole(role);

        if (users.isEmpty()) {
            return new ResponseEntity<>(
                    "No users found with role: " + role,
                    HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok(users);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);

        if (user == null) {
            return new ResponseEntity<>(
                    "User not found with email: " + email,
                    HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok(user);
    }
}
