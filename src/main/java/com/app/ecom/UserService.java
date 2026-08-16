package com.app.ecom;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@Service
public class UserService {
     private List<User> users = new ArrayList<>();
     public List<User> getAllUsers() {
        // Logic to retrieve all users from the database
        return users;
    }
    // public User getUserById(Long id) {
    //     // Logic to retrieve a user by ID from the database
    //     return users.stream()
    //             .filter(user -> user.getId().equals(id))
    //             .findFirst()
    //             .orElse(null);
    // }

    public Optional<User> getUserById(Long id) {
        // Logic to retrieve a user by ID from the database
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
        // return users.stream()
        //     .filter(user -> user.getId().equals(id))
        //     .findFirst()
        //     .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id)); // best industry practice
        // in controller 
        // @GetMapping("/api/users/{id}")
        // public User getUserById(@PathVariable Long id) {
        // // Spring automatically wraps the returned User in a 200 OK response
        // return userService.getUserById(id);
        // }
        // in global exception handler
        // @RestControllerAdvice
        // public class GlobalExceptionHandler {

        // @ExceptionHandler(UserNotFoundException.class)
        //  public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException ex) {
        //     ErrorResponse error = new ErrorResponse(
        //     HttpStatus.NOT_FOUND.value(),
        //     ex.getMessage(),
        //     LocalDateTime.now()
        // );
        // return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        // }
        // }
    }

    public User createUser(User user) {
        // Logic to create a new user in the database
        users.add(user);
        return user;
    }

    public User updateUser(Long id, User updatedUser) {
        // Logic to update an existing user in the database
        Optional<User> existingUser = getUserById(id);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            user.setFirstName(updatedUser.getFirstName());
            user.setLastName(updatedUser.getLastName());
            user.setEmail(updatedUser.getEmail());
            return user;
        }
        return null;
    }
    // Alternate implementation of updateUser method using streams
    public boolean updateUserStatus(long id, User updatedUser) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .map(user -> {
                    user.setFirstName(updatedUser.getFirstName());
                    user.setLastName(updatedUser.getLastName());
                    user.setEmail(updatedUser.getEmail());
                    return true;
                })
                .orElse(false);
    }
}
