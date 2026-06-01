package com.techstore.user.dto;


import java.time.LocalDateTime;

public record ViewHistoryResponse(
        Long id,
        Long productId,
        LocalDateTime viewedAt
) {}