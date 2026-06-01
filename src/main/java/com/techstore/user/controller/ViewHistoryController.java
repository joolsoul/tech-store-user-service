package com.techstore.user.controller;

import com.techstore.user.dto.ViewHistoryPageResponse;
import com.techstore.user.service.ViewHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/views")
@RequiredArgsConstructor
public class ViewHistoryController {

    private final ViewHistoryService viewHistoryService;

    @PostMapping("/{productId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void recordView(
            @PathVariable Long userId,
            @PathVariable Long productId) {
        viewHistoryService.recordView(userId, productId);
    }

    @GetMapping
    public ResponseEntity<ViewHistoryPageResponse> getHistory(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(viewHistoryService.getHistory(userId, page, size));
    }

    @GetMapping("/recent-products")
    public ResponseEntity<List<Long>> getRecentProductIds(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(viewHistoryService.getRecentProductIds(userId, limit));
    }
}