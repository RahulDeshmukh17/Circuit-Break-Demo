package com.user.controller;


import com.user.entity.UserDetails;
import com.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserDetails>> findAllUserDetails() {
        return ResponseEntity.ok(userService.findAllUserDetails());
    }

    @PostMapping("/users")
    public ResponseEntity<UserDetails> createUser(@RequestBody UserDetails userDetails) {
        return ResponseEntity.ok(userService.createUser(userDetails));
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserDetails> getUserDetails(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserDetails(userId));
    }
}
