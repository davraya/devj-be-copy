package com.dr.devj.controllers;


import com.dr.devj.models.Goal;
import com.dr.devj.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.Map;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Endpoint to get the name of a user by their ID
    @GetMapping("/{id}/name")
    public String getNameById(@PathVariable String id) {
        return userService.getNameById(id);
    }

    // Initialize a weekly goal with default values
//    @PostMapping("/{userId}/weekly-goals/new")
//    public Goal createWeeklyGoal(@PathVariable String userId) {
//        Goal weeklyGoal = new Goal(LocalDate.now());
//
//        userService.addWeeklyGoal(userId, weeklyGoal);
//        return weeklyGoal;
//    }


    @GetMapping("/me")
    public ResponseEntity<Object> getUserInfo(Authentication authentication) {
        System.out.println("NAME AUTH" + authentication.getName());
        if (authentication != null && authentication.getPrincipal() instanceof DefaultOAuth2User) {
            DefaultOAuth2User user = (DefaultOAuth2User) authentication.getPrincipal();

            // Retrieve user attributes
            Map<String, Object> userAttributes = user.getAttributes();

            // Return the user attributes with HTTP 200 OK
            return ResponseEntity.ok(userAttributes);
        } else {
            // Return HTTP 401 Unauthorized if authentication is null or invalid
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User is not authenticated.");
        }
    }



}
