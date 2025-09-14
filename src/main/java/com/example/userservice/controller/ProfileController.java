package com.example.userservice.controller;

import com.example.userservice.entity.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    // Get profile by ID
    @GetMapping("/{id}")
    public Optional<User> getProfile(@PathVariable Long id) {
        return userRepository.findById(id);
    }

    // Update profile
    @PutMapping("/{id}")
    public User updateProfile(@PathVariable Long id, @RequestBody User updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setRole(updatedUser.getRole());
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Delete profile
    @DeleteMapping("/{id}")
    public String deleteProfile(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "Profile deleted successfully!";
    }
@GetMapping("/view/{id}")
public String viewProfile(@PathVariable Long id, Model model) {
User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
model.addAttribute("user", user);
return "profile"; // profile.html from templates
}
}
