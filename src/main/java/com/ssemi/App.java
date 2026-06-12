package com.ssemi;

import com.ssemi.controller.MainController;
import com.ssemi.view.ConsoleView;

public class App {

    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        MainController controller = new MainController(view);
        controller.run();
        view.close();
    }
}
