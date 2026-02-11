package com.example.userapp.controller;

import com.example.userapp.entity.User;
import com.example.userapp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.example.userapp.util.CsvHelper;
import org.springframework.web.multipart.MultipartFile;
import com.example.userapp.dto.UserRequest;
import jakarta.validation.Valid;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final UserRepository userRepository;
    // public UserController(UserRepository userRepository) {
    //     this.userRepository = userRepository;
    // }
    private final BCryptPasswordEncoder passwordEncoder;

            public UserController(UserRepository userRepository,
                      BCryptPasswordEncoder passwordEncoder) {
                this.userRepository = userRepository;
                this.passwordEncoder = passwordEncoder;
            }

    // GET all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // CREATE new user
      @PostMapping
          public User createUser(@Valid @RequestBody UserRequest request) {
          User user = new User();
          user.setUsername(request.getUsername());
          user.setPassword(passwordEncoder.encode(request.getPassword()));
          return userRepository.save(user);
     }



    @PostMapping("/upload")
    public String uploadCsv(@RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return "Please upload a CSV file!";
        }

        List<User> users = CsvHelper.csvToUsers(file);
        userRepository.saveAll(users);

        return "CSV uploaded successfully!";
    }
    @PostMapping("/import")
public ResponseEntity<String> importUsers(@RequestParam("file") MultipartFile file) {

    if (file.isEmpty()) {
        return ResponseEntity.badRequest().body("CSV file is empty");
    }

    int successCount = 0;
    int failedCount = 0;

    try (BufferedReader reader = new BufferedReader(
            new InputStreamReader(file.getInputStream()))) {

        String line;
        while ((line = reader.readLine()) != null) {

            String[] data = line.split(",");

            if (data.length < 2 ||
                data[0].isBlank() ||
                data[1].isBlank() ||
                data[1].length() < 6) {
                failedCount++;
                continue;
            }

            User user = new User();
            user.setUsername(data[0].trim());
            user.setPassword(passwordEncoder.encode(data[1].trim()));

            userRepository.save(user);
            successCount++;
        }

    } catch (Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Failed to process CSV file");
    }

    return ResponseEntity.ok(
            "Import completed. Success: " + successCount +
            ", Failed: " + failedCount
    );
}


}
