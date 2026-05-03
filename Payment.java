package oops.e_commerce_new;

import java.util.Scanner;

public class Payment {

    Scanner sc = new Scanner(System.in);

    public int processPayment(int bill) {

        System.out.println("\nSelect Payment Method");
        System.out.println("1. UPI (2% Discount)");
        System.out.println("2. Cash On Delivery");

        System.out.print("Enter here: ");
        int choice = sc.nextInt();

        if (choice == 1) {

            int discount = (bill * 2) / 100;
            bill = bill - discount;

            System.out.println("\nUPI Discount Applied: " + discount);
        }

        return bill;
    }
}