/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugas3;

/**
 *
 * @author siti zahratun aini
 */
import java.util.Scanner;

public class ServiceAccount {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int accountNumber;
        int storedAccount = 12345;
        String statusCode = "valid";
        double amountOfSale;

        System.out.print("Masukkan account number: ");
        accountNumber = input.nextInt();

        if (accountNumber == storedAccount && statusCode.equals("valid")) {

            System.out.print("Masukkan amount of sale: ");
            amountOfSale = input.nextDouble();

            System.out.println("===== INVOICE =====");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Amount of Sale: $" + amountOfSale);

        } 
        else {
            System.out.println("Error: Account tidak valid.");
        }
    }
}
