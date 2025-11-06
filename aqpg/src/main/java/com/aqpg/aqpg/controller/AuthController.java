package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.entity.Role;
import com.aqpg.aqpg.entity.User;
import com.aqpg.aqpg.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody Map<String, String> req) {
        Map<String, Object> response = new HashMap<>();
        String name = req.get("name");
        String email = req.get("email");
        String password = req.get("password");
        String roleStr = req.get("role");

        if (userService.getUserByEmail(email) != null) {
            response.put("success", false);
            response.put("message", "Email already registered");
            return response;
        }

        Role role = Role.valueOf(roleStr);
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password); // In production, hash passwords
        user.setRole(role);

        userService.addUser(user);

        response.put("success", true);
        response.put("message", "Registration successful");
        response.put("user", user); // send back user info
        return response;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> req) {
        Map<String, Object> response = new HashMap<>();
        String email = req.get("email");
        String password = req.get("password");

        User user = userService.getUserByEmail(email);

        if (user == null || !user.getPassword().equals(password)) {
            response.put("success", false);
            response.put("message", "Invalid credentials");
            return response;
        }

        response.put("success", true);
        response.put("message", "Login successful");
        response.put("user", user); // send user info
        return response;
    }
}
