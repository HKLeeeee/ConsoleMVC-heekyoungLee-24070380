package com.ssemi.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Order 도메인 엔티티 단위 테스트 — 상태 전이 검증 중점.
 */
class OrderTest {

    private Order makeOrder() {
        return new Order("ORD-20260612-0001", "S-001", "홍길동", 10);
    }

    @Test
    @DisplayName("신규 주문의 초기 상태는 RESERVED이다")
    void initialStatusIsReserved() {
        assertEquals(OrderStatus.RESERVED, makeOrder().getStatus());
    }

    @Test
    @DisplayName("RESERVED -> CONFIRMED 전이가 가능하다 (재고 충분 경로)")
    void reservedToConfirmed() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.CONFIRMED);
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
    }

    @Test
    @DisplayName("RESERVED -> PRODUCING 전이가 가능하다 (재고 부족 경로)")
    void reservedToProducing() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.PRODUCING);
        assertEquals(OrderStatus.PRODUCING, order.getStatus());
    }

    @Test
    @DisplayName("RESERVED -> REJECTED 전이가 가능하다")
    void reservedToRejected() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.REJECTED);
        assertEquals(OrderStatus.REJECTED, order.getStatus());
    }

    @Test
    @DisplayName("PRODUCING -> CONFIRMED 전이가 가능하다")
    void producingToConfirmed() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.PRODUCING);
        order.changeStatus(OrderStatus.CONFIRMED);
        assertEquals(OrderStatus.CONFIRMED, order.getStatus());
    }

    @Test
    @DisplayName("CONFIRMED -> RELEASE 전이가 가능하다")
    void confirmedToRelease() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.CONFIRMED);
        order.changeStatus(OrderStatus.RELEASE);
        assertEquals(OrderStatus.RELEASE, order.getStatus());
        assertNotNull(order.getCompletedAt());
    }

    @Test
    @DisplayName("RELEASED 상태에서 추가 전이 시 예외를 던진다")
    void releaseIsTerminal() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.CONFIRMED);
        order.changeStatus(OrderStatus.RELEASE);
        assertThrows(IllegalStateException.class,
                () -> order.changeStatus(OrderStatus.CONFIRMED));
    }

    @Test
    @DisplayName("REJECTED 상태에서 추가 전이 시 예외를 던진다")
    void rejectedIsTerminal() {
        Order order = makeOrder();
        order.changeStatus(OrderStatus.REJECTED);
        assertThrows(IllegalStateException.class,
                () -> order.changeStatus(OrderStatus.CONFIRMED));
    }

    @Test
    @DisplayName("RESERVED -> RELEASE 직접 전이는 허용되지 않는다")
    void reservedToReleaseInvalid() {
        Order order = makeOrder();
        assertThrows(IllegalStateException.class,
                () -> order.changeStatus(OrderStatus.RELEASE));
    }

    @Test
    @DisplayName("주문 수량이 0 이하이면 생성 시 예외를 던진다")
    void zeroQuantityThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "S-001", "테스트", 0));
        assertThrows(IllegalArgumentException.class,
                () -> new Order("ORD-001", "S-001", "테스트", -1));
    }
}
