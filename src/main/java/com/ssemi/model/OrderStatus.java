package com.ssemi.model;

/**
 * 주문 상태 열거형.
 *
 * 상태 전이 규칙:
 *   RESERVED --거절--> REJECTED
 *   RESERVED --승인(재고 충분)--> CONFIRMED --출고--> RELEASE
 *   RESERVED --승인(재고 부족)--> PRODUCING --생산완료--> CONFIRMED --출고--> RELEASE
 */
public enum OrderStatus {
    RESERVED,
    REJECTED,
    PRODUCING,
    CONFIRMED,
    RELEASE
}
