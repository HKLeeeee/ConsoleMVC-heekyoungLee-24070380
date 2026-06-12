package com.ssemi.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 주문(Order) 도메인 엔티티.
 * 상태 전이는 반드시 이 클래스의 changeStatus() 를 통해서만 수행한다.
 * 콘솔 입출력을 일절 수행하지 않는다.
 */
public class Order {

    private static final DateTimeFormatter ORDER_ID_FMT = DateTimeFormatter.ofPattern("yyyyMMdd");

    private final String orderId;
    private final String sampleId;
    private final String customerName;
    private final int quantity;
    private OrderStatus status;
    private final LocalDateTime reservedAt;
    private LocalDateTime completedAt;   // 출고 완료 시각

    public Order(String orderId, String sampleId, String customerName, int quantity) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("주문번호는 필수입니다.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("주문 수량은 1 이상이어야 합니다.");
        }
        this.orderId = orderId;
        this.sampleId = sampleId;
        this.customerName = customerName;
        this.quantity = quantity;
        this.status = OrderStatus.RESERVED;
        this.reservedAt = LocalDateTime.now();
    }

    // ---- 상태 전이 메서드 (단일 진입점) ----

    /**
     * 주문 상태를 전이한다. 허용되지 않은 전이 시 예외를 던진다.
     */
    public void changeStatus(OrderStatus newStatus) {
        validateTransition(newStatus);
        this.status = newStatus;
        if (newStatus == OrderStatus.RELEASE) {
            this.completedAt = LocalDateTime.now();
        }
    }

    private void validateTransition(OrderStatus newStatus) {
        switch (this.status) {
            case RESERVED:
                if (newStatus != OrderStatus.CONFIRMED
                        && newStatus != OrderStatus.PRODUCING
                        && newStatus != OrderStatus.REJECTED) {
                    throw new IllegalStateException(transitionError(newStatus));
                }
                break;
            case PRODUCING:
                if (newStatus != OrderStatus.CONFIRMED) {
                    throw new IllegalStateException(transitionError(newStatus));
                }
                break;
            case CONFIRMED:
                if (newStatus != OrderStatus.RELEASE) {
                    throw new IllegalStateException(transitionError(newStatus));
                }
                break;
            case REJECTED:
            case RELEASE:
                throw new IllegalStateException("종결 상태(" + this.status + ")에서는 전이할 수 없습니다.");
            default:
                throw new IllegalStateException("알 수 없는 상태: " + this.status);
        }
    }

    private String transitionError(OrderStatus target) {
        return String.format("상태 전이 불가: %s -> %s", this.status, target);
    }

    // ---- Getters ----

    public String getOrderId() { return orderId; }
    public String getSampleId() { return sampleId; }
    public String getCustomerName() { return customerName; }
    public int getQuantity() { return quantity; }
    public OrderStatus getStatus() { return status; }
    public LocalDateTime getReservedAt() { return reservedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }

    @Override
    public String toString() {
        return String.format("Order{id='%s', sampleId='%s', customer='%s', qty=%d, status=%s}",
                orderId, sampleId, customerName, quantity, status);
    }
}
