package com.ssemi;

import com.ssemi.controller.MainController;
import com.ssemi.view.ConsoleView;

/**
 * 진입점 (Main).
 * Controller를 생성하고 기동하는 역할만 수행한다.
 */
public class App {

    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        MainController controller = new MainController(view);
        controller.run();
        view.close();
    }
}
