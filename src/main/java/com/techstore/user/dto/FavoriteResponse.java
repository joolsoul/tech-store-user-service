package com.techstore.user.dto;

import java.time.LocalDateTime;

public record FavoriteResponse(
        Long id,
        Long productId,
        LocalDateTime createdAt
) {}