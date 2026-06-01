package com.techstore.user.repository;

import com.techstore.user.entity.ViewHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ViewHistoryRepository extends JpaRepository<ViewHistory, Long> {

    Page<ViewHistory> findByUserIdOrderByViewedAtDesc(Long userId, Pageable pageable);

    @Query("""
        SELECT vh.productId FROM ViewHistory vh
        WHERE vh.userId = :userId
        GROUP BY vh.productId
        ORDER BY MAX(vh.viewedAt) DESC
        """)
    List<Long> findRecentProductIds(@Param("userId") Long userId, Pageable pageable);
}