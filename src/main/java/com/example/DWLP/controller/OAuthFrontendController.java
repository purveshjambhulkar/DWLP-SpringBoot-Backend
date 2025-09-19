package com.example.DWLP.controller;

import com.example.DWLP.config.oAuthConfig.GoogleTokenVerifier;
import com.example.DWLP.model.User;
import com.example.DWLP.repository.UserRepository;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class OAuthFrontendController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private GoogleTokenVerifier googleTokenVerifier;

    @PostMapping("/oauth-login")
    public User oauthLogin(@RequestBody Map<String, String> body) throws Exception {
        String idToken = body.get("idToken");
        String roleString = body.get("role");

        GoogleIdToken.Payload payload = googleTokenVerifier.verify(idToken);

        String email = payload.getEmail();
        String name = (String) payload.get("name");

        User.Role role;
        try {
            role = User.Role.valueOf(roleString.toUpperCase());
        } catch (IllegalArgumentException e) {
            role = User.Role.RENTER;
        }

        User.Role finalRole = role;
        return userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setUsername(name);
                    newUser.setRole(finalRole);
                    return userRepository.save(newUser);
                });
    }
}
