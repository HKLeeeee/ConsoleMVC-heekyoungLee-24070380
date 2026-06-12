package com.ssemi.view;

import java.util.Scanner;

/**
 * ConsoleView — 콘솔 입출력 전담 계층.
 * <p>
 * 규칙: 비즈니스 로직을 포함하지 않는다. Model을 직접 수정하지 않는다.
 * 모든 print/println/Scanner 호출은 이 클래스에 집중한다.
 */
public class ConsoleView {

    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    // ---- 메인 메뉴 ----

    /**
     * 메인 메뉴와 요약 정보를 출력한다.
     *
     * @param sampleCount  등록된 시료 수
     * @param totalStock   총 재고
     * @param orderCount   전체 주문 수
     * @param queueCount   생산라인 대기 건수
     */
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

    // ---- 스텁 화면 ----

    public void showNotImplemented(String menuName) {
        System.out.println();
        System.out.println("[" + menuName + "] 기능은 아직 구현되지 않았습니다.");
    }

    // ---- 공통 출력 ----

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

    // ---- 입력 유틸 ----

    /**
     * 한 줄 문자열 입력을 받는다.
     */
    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * 메뉴 번호 입력을 받아 정수로 파싱한다.
     * 파싱 실패 시 -1을 반환하며, 호출자가 잘못된 입력 처리를 담당한다.
     */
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
