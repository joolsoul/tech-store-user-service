package com.techstore.user.dto;

import java.util.List;

public record ViewHistoryPageResponse(
        List<ViewHistoryResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean last
) {}