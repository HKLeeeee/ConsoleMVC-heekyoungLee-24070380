package com.ssemi.model;

/**
 * 시료(Sample) 도메인 엔티티.
 * 비즈니스 로직만 포함하며, 콘솔 입출력을 일절 수행하지 않는다.
 */
public class Sample {

    private final String id;
    private String name;
    private double avgProductionTimeMin;  // 평균 생산시간 (min/ea)
    private double yield;                 // 수율 (0.0 ~ 1.0)
    private int stock;                    // 현재 재고 (ea)

    public Sample(String id, String name, double avgProductionTimeMin, double yield, int stock) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("시료 ID는 필수입니다.");
        }
        if (yield <= 0 || yield > 1.0) {
            throw new IllegalArgumentException("수율은 0 초과 1 이하여야 합니다.");
        }
        if (avgProductionTimeMin <= 0) {
            throw new IllegalArgumentException("평균 생산시간은 0 초과여야 합니다.");
        }
        this.id = id;
        this.name = name;
        this.avgProductionTimeMin = avgProductionTimeMin;
        this.yield = yield;
        this.stock = stock;
    }

    // ---- 비즈니스 메서드 ----

    /**
     * 주어진 주문량에 대해 재고가 충분한지 판별한다.
     */
    public boolean hasEnoughStock(int orderQuantity) {
        return this.stock >= orderQuantity;
    }

    /**
     * 재고를 차감한다. 재고 부족 시 예외를 던진다.
     */
    public void decreaseStock(int quantity) {
        if (this.stock < quantity) {
            throw new IllegalStateException("재고 부족: 요청=" + quantity + ", 현재=" + this.stock);
        }
        this.stock -= quantity;
    }

    /**
     * 재고를 증가시킨다.
     */
    public void increaseStock(int quantity) {
        this.stock += quantity;
    }

    // ---- Getters ----

    public String getId() { return id; }
    public String getName() { return name; }
    public double getAvgProductionTimeMin() { return avgProductionTimeMin; }
    public double getYield() { return yield; }
    public int getStock() { return stock; }

    // ---- Setters (등록 후 수정 가능한 속성) ----

    public void setName(String name) { this.name = name; }
    public void setAvgProductionTimeMin(double avgProductionTimeMin) { this.avgProductionTimeMin = avgProductionTimeMin; }
    public void setYield(double yield) { this.yield = yield; }

    @Override
    public String toString() {
        return String.format("Sample{id='%s', name='%s', yield=%.2f, stock=%d}", id, name, yield, stock);
    }
}
