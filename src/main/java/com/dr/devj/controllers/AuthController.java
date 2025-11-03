package com.dr.devj.controllers;

import com.dr.devj.models.User;
import com.dr.devj.repository.UserRepository;
import com.dr.devj.security.JwtTokenUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtTokenUtil jwtTokenUtil;
    private final UserRepository userRepository; // Used for personalized queries


    public AuthController(JwtTokenUtil jwtTokenUtil, UserRepository userRepository) {
        this.jwtTokenUtil = jwtTokenUtil;
        this.userRepository = userRepository;
    }

    @PostMapping("/token")
    public ResponseEntity<Map<String, Object>> validateToken(@RequestBody Map<String, String> tokenPayload) {
        String token = tokenPayload.get("token");

        // Call Google's token validation endpoint
        String googleTokenValidationUrl = "https://oauth2.googleapis.com/tokeninfo?id_token=" + token;

        try {
            RestTemplate restTemplate = new RestTemplate();
            Map<String, Object> response = restTemplate.getForObject(googleTokenValidationUrl, Map.class);

            if (response == null || response.get("email") == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid token"));
            }

            // Extract user details from Google's response
            String email = response.get("email").toString();
            String userId = response.get("sub").toString(); // Google's unique user ID
            String name = response.get("name").toString();
            String picture = response.get("picture").toString();

            // Generate an internal JWT for the authenticated user
            String jwtToken = jwtTokenUtil.generateToken(email, "USER");

            if (userRepository.findById(userId).isEmpty()) {
                // Create a new user if they don't exist
                createNewUser(email, name, userId);
            }

            // Return user info and JWT token
            return ResponseEntity.ok(Map.of(
                    "email", email,
                    "name", name,
                    "userId", userId,
                    "picture", picture,
                    "jwtToken", jwtToken
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Token validation failed", "details", e.getMessage()));
        }
    }

    private void createNewUser(String email, String name, String userId) {
       User newUser = new User();
       newUser.setId(userId);
       newUser.setEmail(email);
       newUser.setName(name);
       userRepository.save(newUser);

    }
}
