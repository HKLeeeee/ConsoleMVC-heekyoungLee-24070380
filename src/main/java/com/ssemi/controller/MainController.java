package com.ssemi.controller;

import com.ssemi.view.ConsoleView;
import com.ssemi.view.MenuInput;

/**
 * MainController — 메뉴 라우팅과 Model/View 중개 담당.
 * <p>
 * 규칙: 직접 콘솔 입출력을 수행하지 않는다. View를 통해 입출력하고,
 *       도메인 규칙은 Model(서비스/엔티티) 계층에 위임한다.
 */
public class MainController {

    private final ConsoleView view;
    private boolean running;

    public MainController(ConsoleView view) {
        this.view = view;
        this.running = false;
    }

    // ---- 메인 루프 ----

    /**
     * 메뉴 루프를 시작한다. [0] 입력 시 정상 종료된다.
     */
    public void run() {
        running = true;
        while (running) {
            // 요약 정보는 실제 서비스 계층에서 조회하게 되며,
            // 스켈레톤 단계에서는 0으로 고정한다.
            view.showMainMenu(0, 0, 0, 0);
            int input = view.readMenuNumber();
            route(input);
        }
    }

    /**
     * 메뉴 번호를 각 핸들러로 라우팅한다.
     * 범위 외 입력은 오류 메시지를 출력한 뒤 메뉴로 돌아간다.
     *
     * @param input 사용자 입력 정수 (파싱 실패 시 MenuInput.INVALID)
     */
    public void route(int input) {
        if (!MenuInput.isValid(input)) {
            view.showError("올바른 메뉴 번호(0~6)를 입력하세요.");
            return;
        }

        switch (input) {
            case MenuInput.EXIT:
                handleExit();
                break;
            case MenuInput.SAMPLE:
                handleSampleManagement();
                break;
            case MenuInput.ORDER:
                handleOrderReservation();
                break;
            case MenuInput.APPROVE:
                handleOrderApproval();
                break;
            case MenuInput.MONITOR:
                handleMonitoring();
                break;
            case MenuInput.PRODUCTION:
                handleProductionLine();
                break;
            case MenuInput.RELEASE:
                handleRelease();
                break;
            default:
                view.showError("처리할 수 없는 메뉴 번호입니다: " + input);
        }
    }

    // ---- 각 메뉴 핸들러 (스텁) ----

    private void handleExit() {
        running = false;
        view.showGoodbye();
    }

    private void handleSampleManagement() {
        view.showNotImplemented("시료 관리");
    }

    private void handleOrderReservation() {
        view.showNotImplemented("시료 주문 (접수)");
    }

    private void handleOrderApproval() {
        view.showNotImplemented("주문 승인/거절");
    }

    private void handleMonitoring() {
        view.showNotImplemented("모니터링");
    }

    private void handleProductionLine() {
        view.showNotImplemented("생산라인 조회");
    }

    private void handleRelease() {
        view.showNotImplemented("출고 처리");
    }

    // ---- 상태 조회 (테스트 지원) ----

    public boolean isRunning() {
        return running;
    }
}
