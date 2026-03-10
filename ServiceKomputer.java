/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugas3;

/**
 *
 * @author siti zahratun aini
 */
import java.util.Scanner;

public class ServiceKomputer {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int computerAmount;
        int peripheral;
        int serviceTime;
        double baseFee = 0;
        double additionalFee = 0;
        char dropOff;

        System.out.print("Jumlah komputer: ");
        computerAmount = input.nextInt();

        System.out.print("Jumlah peripheral: ");
        peripheral = input.nextInt();

        System.out.print("Jam service (0-23): ");
        serviceTime = input.nextInt();

        System.out.print("Drop off dan pick up sendiri? (y/n): ");
        dropOff = input.next().charAt(0);

        if (computerAmount == 1 || computerAmount == 2) {
            baseFee = 50;
        } 
        else if (computerAmount >= 3 && computerAmount <= 10) {
            baseFee = 100;
            additionalFee = 10 * peripheral;
        } 
        else if (computerAmount > 10) {
            baseFee = 500;
            additionalFee = 10 * peripheral;
        }

        if (serviceTime < 8 || serviceTime > 17) {
            baseFee = baseFee * 2;
        }

        if (dropOff == 'y' || dropOff == 'Y') {
            baseFee = baseFee / 2;
        }

        double totalCost = baseFee + additionalFee;

        System.out.println("Total biaya service: $" + totalCost);

    }
}
