package com.ssemi.view;

/**
 * 메뉴 입력 상수 정의.
 * 매직넘버 사용을 방지한다.
 */
public final class MenuInput {

    public static final int EXIT    = 0;
    public static final int SAMPLE  = 1;
    public static final int ORDER   = 2;
    public static final int APPROVE = 3;
    public static final int MONITOR = 4;
    public static final int PRODUCTION = 5;
    public static final int RELEASE = 6;

    /** 파싱 실패 또는 범위 외 입력을 나타내는 sentinel 값. */
    public static final int INVALID = -1;

    public static final int MIN_MENU = EXIT;
    public static final int MAX_MENU = RELEASE;

    private MenuInput() {}

    /**
     * 입력값이 유효한 메뉴 번호인지 판별한다.
     */
    public static boolean isValid(int input) {
        return input >= MIN_MENU && input <= MAX_MENU;
    }
}
