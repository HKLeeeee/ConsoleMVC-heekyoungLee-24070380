package com.ssemi.view;

import java.util.Scanner;

public class ConsoleView {

    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void showMainMenu(int sampleCount, int totalStock, int orderCount, int queueCount) {
        System.out.println();
        System.out.println("==========================================");
        System.out.println("     S-Semi 시료 생산주문관리 시스템");
        System.out.println("==========================================");
        System.out.printf("  등록 시료: %d건  |  총 재고: %d ea%n", sampleCount, totalStock);
        System.out.printf("  전체 주문: %d건  |  생산대기: %d건%n", orderCount, queueCount);
        System.out.println("------------------------------------------");
        System.out.println("  [1] 시료 관리");
        System.out.println("  [2] 시료 주문 (접수)");
        System.out.println("  [3] 주문 승인/거절");
        System.out.println("  [4] 모니터링");
        System.out.println("  [5] 생산라인 조회");
        System.out.println("  [6] 출고 처리");
        System.out.println("  [0] 종료");
        System.out.println("==========================================");
        System.out.print("메뉴 번호를 입력하세요: ");
    }

    public void showNotImplemented(String menuName) {
        System.out.println();
        System.out.println("[" + menuName + "] 기능은 아직 구현되지 않았습니다.");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String message) {
        System.out.println("[오류] " + message);
    }

    public void showGoodbye() {
        System.out.println();
        System.out.println("시스템을 종료합니다. 감사합니다.");
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readMenuNumber() {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return MenuInput.INVALID;
        }
    }

    public void close() {
        scanner.close();
    }
}
