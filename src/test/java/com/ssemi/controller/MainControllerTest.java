package com.ssemi.controller;

import com.ssemi.view.ConsoleView;
import com.ssemi.view.MenuInput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * MainController 단위 테스트.
 * View 는 실제 ConsoleView 를 stdout 캡처 방식으로 검증한다.
 * Scanner 의존 메서드(readMenuNumber)는 route() 를 직접 호출하여 우회한다.
 */
class MainControllerTest {

    private ByteArrayOutputStream outCapture;
    private ConsoleView view;
    private MainController controller;

    @BeforeEach
    void setUp() {
        outCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outCapture));

        // Scanner 사용 없이 route()만 테스트하므로 빈 InputStream 전달
        view = new ConsoleView();
        controller = new MainController(view);
    }

    // ---- MenuInput 유효성 검사 ----

    @Test
    @DisplayName("0~6 범위의 입력은 유효한 메뉴 번호로 인정된다")
    void validMenuRange() {
        for (int i = MenuInput.MIN_MENU; i <= MenuInput.MAX_MENU; i++) {
            assertTrue(MenuInput.isValid(i), "입력 " + i + " 은 유효해야 합니다.");
        }
    }

    @Test
    @DisplayName("음수 또는 7 이상 입력은 유효하지 않은 메뉴 번호로 처리된다")
    void invalidMenuRange() {
        assertFalse(MenuInput.isValid(-1), "-1 은 유효하지 않아야 합니다.");
        assertFalse(MenuInput.isValid(7),  "7 은 유효하지 않아야 합니다.");
        assertFalse(MenuInput.isValid(Integer.MIN_VALUE));
        assertFalse(MenuInput.isValid(Integer.MAX_VALUE));
    }

    // ---- 컨트롤러 라우팅 ----

    @Test
    @DisplayName("[0] 입력 시 isRunning()이 false로 전환된다")
    void exitMenuStopsLoop() {
        // run()을 직접 호출하면 Scanner 블로킹이 발생하므로 route() 단독 호출
        controller.route(MenuInput.EXIT);

        assertFalse(controller.isRunning(), "EXIT 입력 후 isRunning() 은 false여야 합니다.");
        String output = outCapture.toString();
        assertTrue(output.contains("종료"), "종료 메시지가 출력되어야 합니다.");
    }

    @Test
    @DisplayName("[1] 시료 관리 선택 시 미구현 메시지가 출력된다")
    void sampleMenuShowsNotImplemented() {
        controller.route(MenuInput.SAMPLE);

        String output = outCapture.toString();
        assertTrue(output.contains("시료 관리"), "시료 관리 메시지가 출력되어야 합니다.");
        assertTrue(output.contains("구현"), "미구현 안내 메시지가 포함되어야 합니다.");
    }

    @Test
    @DisplayName("[2] 시료 주문 선택 시 미구현 메시지가 출력된다")
    void orderMenuShowsNotImplemented() {
        controller.route(MenuInput.ORDER);
        assertTrue(outCapture.toString().contains("시료 주문"));
    }

    @Test
    @DisplayName("[3] 주문 승인/거절 선택 시 미구현 메시지가 출력된다")
    void approveMenuShowsNotImplemented() {
        controller.route(MenuInput.APPROVE);
        assertTrue(outCapture.toString().contains("주문 승인"));
    }

    @Test
    @DisplayName("[4] 모니터링 선택 시 미구현 메시지가 출력된다")
    void monitorMenuShowsNotImplemented() {
        controller.route(MenuInput.MONITOR);
        assertTrue(outCapture.toString().contains("모니터링"));
    }

    @Test
    @DisplayName("[5] 생산라인 조회 선택 시 미구현 메시지가 출력된다")
    void productionMenuShowsNotImplemented() {
        controller.route(MenuInput.PRODUCTION);
        assertTrue(outCapture.toString().contains("생산라인"));
    }

    @Test
    @DisplayName("[6] 출고 처리 선택 시 미구현 메시지가 출력된다")
    void releaseMenuShowsNotImplemented() {
        controller.route(MenuInput.RELEASE);
        assertTrue(outCapture.toString().contains("출고 처리"));
    }

    @Test
    @DisplayName("범위 외 입력 시 오류 메시지가 출력된다")
    void invalidInputShowsError() {
        controller.route(MenuInput.INVALID);

        String output = outCapture.toString();
        assertTrue(output.contains("오류") || output.contains("올바른"),
                "잘못된 입력에 대해 오류 메시지가 출력되어야 합니다.");
    }
}
