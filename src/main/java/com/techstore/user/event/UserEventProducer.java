package com.techstore.user.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendProductViewed(Long userId, Long productId) {
        var event = Map.of(
                "type", "PRODUCT_VIEWED",
                "userId", userId,
                "productId", productId,
                "timestamp", Instant.now().toString()
        );

        kafkaTemplate.send("user.events", userId.toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send PRODUCT_VIEWED event: {}", ex.getMessage());
                    } else {
                        log.debug("PRODUCT_VIEWED event sent for user {} product {}", userId, productId);
                    }
                });
    }

    public void sendFavoriteAdded(Long userId, Long productId) {
        var event = Map.of(
                "type", "FAVORITE_ADDED",
                "userId", userId,
                "productId", productId,
                "timestamp", Instant.now().toString()
        );

        kafkaTemplate.send("user.events", userId.toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send FAVORITE_ADDED event: {}", ex.getMessage());
                    } else {
                        log.debug("FAVORITE_ADDED event sent for user {} product {}", userId, productId);
                    }
                });
    }

    public void sendFavoriteRemoved(Long userId, Long productId) {
        var event = Map.of(
                "type", "FAVORITE_REMOVED",
                "userId", userId,
                "productId", productId,
                "timestamp", Instant.now().toString()
        );

        kafkaTemplate.send("user.events", userId.toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send FAVORITE_REMOVED event: {}", ex.getMessage());
                    } else {
                        log.debug("FAVORITE_REMOVED event sent for user {} product {}", userId, productId);
                    }
                });
    }
}