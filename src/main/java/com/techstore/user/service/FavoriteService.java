package com.techstore.user.service;

import com.techstore.user.dto.FavoriteResponse;
import com.techstore.user.entity.Favorite;
import com.techstore.user.event.UserEventProducer;
import com.techstore.user.repository.FavoriteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserEventProducer eventProducer;

    @Transactional(readOnly = true)
    public List<FavoriteResponse> getUserFavorites(Long userId) {
        return favoriteRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public boolean isFavorite(Long userId, Long productId) {
        return favoriteRepository.existsByUserIdAndProductId(userId, productId);
    }

    @Transactional
    public FavoriteResponse addFavorite(Long userId, Long productId) {
        if (favoriteRepository.existsByUserIdAndProductId(userId, productId)) {
            return toResponse(favoriteRepository.findByUserIdAndProductId(userId, productId).orElseThrow());
        }

        Favorite favorite = Favorite.builder()
                .userId(userId)
                .productId(productId)
                .build();

        favorite = favoriteRepository.save(favorite);

        eventProducer.sendFavoriteAdded(userId, productId);

        return toResponse(favorite);
    }

    @Transactional
    public void removeFavorite(Long userId, Long productId) {
        favoriteRepository.deleteByUserIdAndProductId(userId, productId);

        eventProducer.sendFavoriteRemoved(userId, productId);
    }

    private FavoriteResponse toResponse(Favorite favorite) {
        return new FavoriteResponse(
                favorite.getId(),
                favorite.getProductId(),
                favorite.getCreatedAt()
        );
    }
}