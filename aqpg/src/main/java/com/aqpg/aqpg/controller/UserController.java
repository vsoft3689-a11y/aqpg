package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.entity.User;
import com.aqpg.aqpg.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // ✅ allow frontend access
public class UserController {

    private final UserService userService;

    // ✅ Fetch all faculty users
    @GetMapping("/faculty")
    public List<User> getFacultyUsers() {
        return userService.getFacultyUsers();
    }

    // ✅ Fetch all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok(
                    java.util.Map.of(
                            "success", true,
                            "message", "User deleted successfully"
                    )
            );
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    java.util.Map.of(
                            "success", false,
                            "message", "Error deleting user: " + e.getMessage()
                    )
            );
        }
    }


//    @DeleteMapping("/{id}")
//    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
//        try {
//            userService.deleteUser(id);
//            return ResponseEntity.ok("User deleted successfully");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Error deleting user: " + e.getMessage());
//        }
//    }

}
