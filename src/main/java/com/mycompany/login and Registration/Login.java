/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login;

/**
 *
 * @author Otlotleng Hendrick Mogomotsi
 */
import java.util.Scanner;

public class Login {

    // these should match what was registered
    static String savedUser = "user_1";
    static String savedPass = "Pass@123";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---- Login ----");

        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        // check username format first
        if (checkUser(u) == false) {
            System.out.println("Username format is wrong.");
            return;
        }

        // check password rules
        if (checkPass(p) == false) {
            System.out.println("Password format is wrong.");
            return;
        }

        // now check if details match
        if (loginUser(u, p)) {
            System.out.println("A successful login");
        } else {
            System.out.println("A failed login");
        }
    }

    // username check
    public static boolean checkUser(String u) {

        if (u.contains("_") && u.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

    // password check
    public static boolean checkPass(String p) {

        boolean cap = false;
        boolean num = false;
        boolean special = false;

        if (p.length() < 8) {
            return false;
        }

        for (int i = 0; i < p.length(); i++) {

            char c = p.charAt(i);

            if (Character.isUpperCase(c)) {
                cap = true;
            } else if (Character.isDigit(c)) {
                num = true;
            } else if (!Character.isLetterOrDigit(c)) {
                special = true;
            }
        }

        if (cap && num && special) {
            return true;
        } else {
            return false;
        }
    }

    // actual login check
    public static boolean loginUser(String u, String p) {

        if (u.equals(savedUser) && p.equals(savedPass)) {
            return true;
        } else {
            return false;
        }
    }
}
