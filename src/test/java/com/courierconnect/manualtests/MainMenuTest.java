package com.courierconnect.manualtests;

import com.courierconnect.menu.MainMenu;

public class MainMenuTest {

    public static void main(String[] args) {

        MainMenu menu = new MainMenu();

        System.out.println("=== TESTING MAIN MENU ===");
        System.out.println("The menu will now start. Please interact manually.");
        System.out.println("This test demonstrates that the menu loads correctly.");

        menu.show();

        System.out.println("=== MAIN MENU TEST FINISHED ===");
    }
}
