package com.ssemi.view;

public final class MenuInput {

    public static final int EXIT       = 0;
    public static final int SAMPLE     = 1;
    public static final int ORDER      = 2;
    public static final int APPROVE    = 3;
    public static final int MONITOR    = 4;
    public static final int PRODUCTION = 5;
    public static final int RELEASE    = 6;

    public static final int INVALID  = -1;
    public static final int MIN_MENU = EXIT;
    public static final int MAX_MENU = RELEASE;

    private MenuInput() {}

    public static boolean isValid(int input) {
        return input >= MIN_MENU && input <= MAX_MENU;
    }
}
