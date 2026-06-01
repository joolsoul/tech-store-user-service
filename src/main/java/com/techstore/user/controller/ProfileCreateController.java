package com.techstore.user.controller;

import com.techstore.user.dto.UserProfileResponse;
import com.techstore.user.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ProfileCreateController {

    private final ProfileService profileService;

    @PostMapping("/api/users/profile")
    public ResponseEntity<UserProfileResponse> createProfile(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        String email = (String) body.getOrDefault("email", "");
        String firstName = (String) body.getOrDefault("firstName", "");
        String lastName = (String) body.getOrDefault("lastName", "");

        return ResponseEntity.ok(profileService.createFromAuth(userId, email, firstName, lastName));
    }
}