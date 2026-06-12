package com.ssemi.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample 도메인 엔티티 단위 테스트.
 */
class SampleTest {

    @Test
    @DisplayName("유효한 인자로 Sample을 생성할 수 있다")
    void createSampleSuccess() {
        Sample sample = new Sample("S-001", "SiC 파워기판-6인치", 0.8, 0.92, 100);

        assertEquals("S-001", sample.getId());
        assertEquals("SiC 파워기판-6인치", sample.getName());
        assertEquals(0.8, sample.getAvgProductionTimeMin());
        assertEquals(0.92, sample.getYield());
        assertEquals(100, sample.getStock());
    }

    @Test
    @DisplayName("재고가 충분할 때 hasEnoughStock()은 true를 반환한다")
    void hasEnoughStock_true() {
        Sample sample = new Sample("S-001", "test", 1.0, 0.9, 50);
        assertTrue(sample.hasEnoughStock(50));
        assertTrue(sample.hasEnoughStock(1));
    }

    @Test
    @DisplayName("재고가 부족할 때 hasEnoughStock()은 false를 반환한다")
    void hasEnoughStock_false() {
        Sample sample = new Sample("S-001", "test", 1.0, 0.9, 30);
        assertFalse(sample.hasEnoughStock(31));
        assertFalse(sample.hasEnoughStock(100));
    }

    @Test
    @DisplayName("decreaseStock()은 재고를 정확히 차감한다")
    void decreaseStock_success() {
        Sample sample = new Sample("S-001", "test", 1.0, 0.9, 100);
        sample.decreaseStock(40);
        assertEquals(60, sample.getStock());
    }

    @Test
    @DisplayName("재고 부족 시 decreaseStock()은 예외를 던진다")
    void decreaseStock_throwsOnInsufficient() {
        Sample sample = new Sample("S-001", "test", 1.0, 0.9, 10);
        assertThrows(IllegalStateException.class, () -> sample.decreaseStock(11));
    }

    @Test
    @DisplayName("increaseStock()은 재고를 정확히 증가시킨다")
    void increaseStock_success() {
        Sample sample = new Sample("S-001", "test", 1.0, 0.9, 10);
        sample.increaseStock(20);
        assertEquals(30, sample.getStock());
    }

    @Test
    @DisplayName("수율이 0 이하이면 생성 시 예외를 던진다")
    void invalidYieldThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Sample("S-002", "bad", 1.0, 0.0, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new Sample("S-002", "bad", 1.0, -0.1, 0));
    }

    @Test
    @DisplayName("수율이 1 초과이면 생성 시 예외를 던진다")
    void yieldAboveOneThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Sample("S-002", "bad", 1.0, 1.1, 0));
    }
}
