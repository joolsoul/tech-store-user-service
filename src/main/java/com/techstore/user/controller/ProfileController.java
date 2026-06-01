package com.techstore.user.controller;

import com.techstore.user.dto.UserProfileResponse;
import com.techstore.user.dto.UserProfileUpdateRequest;
import com.techstore.user.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/{userId}/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public ResponseEntity<UserProfileResponse> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(profileService.getByUserId(userId));
    }

    @PutMapping
    public ResponseEntity<UserProfileResponse> updateProfile(
            @PathVariable Long userId,
            @RequestBody UserProfileUpdateRequest request) {
        return ResponseEntity.ok(profileService.createOrUpdate(userId, request));
    }
}