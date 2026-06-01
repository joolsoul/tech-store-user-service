package com.techstore.user.dto;


import java.time.LocalDateTime;

public record UserProfileResponse(
        Long id,
        Long userId,
        String firstName,
        String lastName,
        String phone,
        String address,
        LocalDateTime createdAt
) {}