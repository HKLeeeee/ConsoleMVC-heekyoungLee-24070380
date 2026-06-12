package com.ssemi.controller;

import com.ssemi.view.ConsoleView;
import com.ssemi.view.MenuInput;

public class MainController {

    private final ConsoleView view;
    private boolean running;

    public MainController(ConsoleView view) {
        this.view = view;
        this.running = false;
    }

    public void run() {
        running = true;
        while (running) {
            view.showMainMenu(0, 0, 0, 0);
            int input = view.readMenuNumber();
            route(input);
        }
    }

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

    public boolean isRunning() {
        return running;
    }
}
