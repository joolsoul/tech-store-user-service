package com.techstore.user.service;

import com.techstore.user.dto.ViewHistoryPageResponse;
import com.techstore.user.dto.ViewHistoryResponse;
import com.techstore.user.entity.ViewHistory;
import com.techstore.user.event.UserEventProducer;
import com.techstore.user.repository.ViewHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ViewHistoryService {

    private final ViewHistoryRepository viewHistoryRepository;
    private final UserEventProducer eventProducer;

    @Transactional
    public void recordView(Long userId, Long productId) {
        ViewHistory view = ViewHistory.builder()
                .userId(userId)
                .productId(productId)
                .build();

        viewHistoryRepository.save(view);

        eventProducer.sendProductViewed(userId, productId);
    }

    @Transactional(readOnly = true)
    public ViewHistoryPageResponse getHistory(Long userId, int page, int size) {
        Page<ViewHistory> result = viewHistoryRepository
                .findByUserIdOrderByViewedAtDesc(userId, PageRequest.of(page, size));

        List<ViewHistoryResponse> content = result.getContent().stream()
                .map(this::toResponse)
                .toList();

        return new ViewHistoryPageResponse(
                content,
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages(),
                result.isLast()
        );
    }

    @Transactional(readOnly = true)
    public List<Long> getRecentProductIds(Long userId, int limit) {
        return viewHistoryRepository.findRecentProductIds(userId, PageRequest.of(0, limit));
    }

    private ViewHistoryResponse toResponse(ViewHistory view) {
        return new ViewHistoryResponse(
                view.getId(),
                view.getProductId(),
                view.getViewedAt()
        );
    }
}