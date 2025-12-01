package com.project.main;

import java.util.Scanner;
import com.project.menu.Menu;

public class Login {

    public void authenticate() {

        Scanner sc = new Scanner(System.in);
        Menu me = new Menu();

        System.out.print("Enter the username: ");
        String username = sc.next().trim();

        System.out.print("Enter the password: ");
        String password = sc.next().trim();

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Username and Password cannot be empty");
            return;  // stop here
        }

        if (username.equals("admin") && password.equals("pass123")) {
            me.ShowMenu();
        } else {
            System.out.println("Invalid Credentials");
        }

      
    }
}
