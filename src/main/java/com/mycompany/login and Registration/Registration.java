/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registration;

/**
 *
 * @author Otlotleng Hendrick Mogomotsi
 */
import java.util.Scanner;

public class Registration {

    static String user;
    static String pass;
    static String phone;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("---- Registration ----");

        // username
        System.out.print("Enter username: ");
        user = sc.nextLine();

        if (checkUser(user) == true) {
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username must have '_' and be max 5 characters.");
            return;
        }

        // password
        System.out.print("Enter password: ");
        pass = sc.nextLine();

        if (checkPass(pass)) {
            System.out.println("Password successfully captured .");
        } else {
            System.out.println("Password needs 8 chars, capital letter, number and special charact.");
            return;
        }

        // phone number
        System.out.print("Enter phone (+27...): ");
        phone = sc.nextLine();

        if (checkPhone(phone)) {
            System.out.println("Cell phone number successfully added.");
        } else {
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            return;
        }

        System.out.println("Registration done");
    }

    // check username
    public static boolean checkUser(String u) {
        if (u.contains("_") && u.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

    // check password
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

    // check phone number
    public static boolean checkPhone(String ph) {

        if (ph.startsWith("+27") && ph.length() == 12) {
            return true;
        } else {
            return false;
        }
    }
}