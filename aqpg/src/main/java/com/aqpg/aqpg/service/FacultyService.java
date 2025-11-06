package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.User;
import com.aqpg.aqpg.entity.Role;
import com.aqpg.aqpg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FacultyService {

    private final UserRepository userRepository;

    // ✅ Add or Save Faculty
    public User saveFaculty(User faculty) {
        faculty.setRole(Role.FACULTY);
        return userRepository.save(faculty);
    }

    // ✅ Get all faculty
    public List<User> getAllFaculty() {
        return userRepository.findByRole(Role.FACULTY);
    }

    // ✅ Get faculty by ID
    public User getFacultyById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // ✅ Delete faculty by ID
    public void deleteFaculty(Long id) {
        userRepository.deleteById(id);
    }
}
