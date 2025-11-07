package com.mini.timedeal.domain;

import com.mini.timedeal.enums.PromotionStatus;

import java.time.LocalDateTime;

/**
 * 프로모션
 */
public class Promotion {
    private Long id;
    private Long productId;
    private PromotionStatus status;
    private Integer discountRate;
    private Integer totalQuantity;
    private Integer issuedQuantity;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
