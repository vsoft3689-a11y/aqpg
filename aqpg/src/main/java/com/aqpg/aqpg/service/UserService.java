package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.Faculty;
import com.aqpg.aqpg.entity.Role;
import com.aqpg.aqpg.entity.User;
import com.aqpg.aqpg.repository.FacultyRepository;
import com.aqpg.aqpg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final FacultyRepository facultyRepository;

    // ✅ Add new user
    public User addUser(User user) {
        User savedUser = userRepository.save(user);

        // ✅ If user is Faculty, also save in Faculty table
        if (savedUser.getRole() == Role.FACULTY) {
            Faculty faculty = new Faculty();
            faculty.setName(savedUser.getName());
            faculty.setEmail(savedUser.getEmail());
            faculty.setUsername(savedUser.getUsername());
            faculty.setPassword(savedUser.getPassword());
            faculty.setRole(savedUser.getRole());
            facultyRepository.save(faculty);
        }

        return savedUser;
    }

    // ✅ Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // ✅ Get user by email (used in AuthController)
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    // ✅ Get all faculty users
    public List<User> getFacultyUsers() {
        return userRepository.findByRole(Role.FACULTY);
    }

    // ✅ Delete user by ID (and remove faculty if needed)
    public boolean deleteUser(Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) return false;

        if (user.getRole() == Role.FACULTY) {
            Faculty faculty = facultyRepository.findByEmail(user.getEmail()).orElse(null);
            if (faculty != null) facultyRepository.delete(faculty);
        }

        userRepository.deleteById(id);
        return true;
    }
}
