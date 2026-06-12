package com.ssemi.model;

public class Sample {

    private final String id;
    private String name;
    private double avgProductionTimeMin;
    private double yield;
    private int stock;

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

    public boolean hasEnoughStock(int orderQuantity) {
        return this.stock >= orderQuantity;
    }

    public void decreaseStock(int quantity) {
        if (this.stock < quantity) {
            throw new IllegalStateException("재고 부족: 요청=" + quantity + ", 현재=" + this.stock);
        }
        this.stock -= quantity;
    }

    public void increaseStock(int quantity) {
        this.stock += quantity;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getAvgProductionTimeMin() { return avgProductionTimeMin; }
    public double getYield() { return yield; }
    public int getStock() { return stock; }

    public void setName(String name) { this.name = name; }
    public void setAvgProductionTimeMin(double avgProductionTimeMin) { this.avgProductionTimeMin = avgProductionTimeMin; }
    public void setYield(double yield) { this.yield = yield; }

    @Override
    public String toString() {
        return String.format("Sample{id='%s', name='%s', yield=%.2f, stock=%d}", id, name, yield, stock);
    }
}
