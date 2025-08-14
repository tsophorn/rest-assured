package com.example.restassured_test.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/users")
public class UserController {

    // In-memory user storage
    private final Map<Integer, User> userDb = new HashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    // Constructor to add initial users
    public UserController() {
        userDb.put(1, new User(1, "John Doe", "john@example.com"));
        userDb.put(2, new User(2, "Jane Doe", "jane@example.com"));
        idCounter.set(3);
    }

    // GET /users - list all users
    @GetMapping
    public List<User> getAllUsers() {
        return new ArrayList<>(userDb.values());
    }

    // GET /users/{id} - get user by id
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id) {
        User user = userDb.get(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    // POST /users - create new user
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        int newId = idCounter.getAndIncrement();
        user.setId(newId);
        userDb.put(newId, user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    // PUT /users/{id} - update existing user
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable int id, @RequestBody User updatedUser) {
        User existingUser = userDb.get(id);
        if (existingUser == null) {
            return ResponseEntity.notFound().build();
        }
        updatedUser.setId(id);
        userDb.put(id, updatedUser);
        return ResponseEntity.ok(updatedUser);
    }

    // DELETE /users/{id} - delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
        User removedUser = userDb.remove(id);
        if (removedUser == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    // User model class
    public static class User {
        private Integer id;
        private String name;
        private String email;

        public User() {}
        public User(Integer id, String name, String email) {
            this.id = id;
            this.name = name;
            this.email = email;
        }

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}
