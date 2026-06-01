package com.techstore.user.dto;

public record UserProfileUpdateRequest(
        String firstName,
        String lastName,
        String phone,
        String address
) {}