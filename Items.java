package oops.e_commerce_new;

import java.util.Scanner;

public class Items {

    private Customer customer;
    private Purchase purchase;
    Scanner sc = new Scanner(System.in);

    public Items(Customer customer) {
        this.customer = customer;
        this.purchase = customer.getPurchase();
        startShopping();
    }

    private void startShopping() {

        char decision;

        System.out.println("\nWelcome " + customer.getName() + ", Happy shopping ;)");

        do {

            displayItems();

            System.out.print("\nSelect Item Number: ");
            int item = sc.nextInt();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            addItemToCart(item, qty);

            System.out.print("Add more items? (Y/N): ");
            decision = sc.next().charAt(0);

        } while (decision == 'Y' || decision == 'y');

        checkout();
    }

    private void displayItems() {

        System.out.println("\nAvailable Items\n_______________\n");
        System.out.println("1. Laptop - 50000");
        System.out.println("2. Television - 30000");
        System.out.println("3. Fridge - 20000");
        System.out.println("4. Mobile - 10000");
        System.out.println("5. Airpods - 3000");
        System.out.println("6. Watch - 1000");
    }

    private void addItemToCart(int item, int qty) {

        switch (item) {

            case 1:
                purchase.addToCart("Laptop", qty, 50000);
                break;

            case 2:
                purchase.addToCart("Television", qty, 30000);
                break;

            case 3:
                purchase.addToCart("Fridge", qty, 20000);
                break;

            case 4:
                purchase.addToCart("Mobile", qty, 10000);
                break;

            case 5:
                purchase.addToCart("Airpods", qty, 3000);
                break;

            case 6:
                purchase.addToCart("Watch", qty, 1000);
                break;

            default:
                System.out.println("Invalid Item");
        }
    }

    private void checkout() {

        int bill = purchase.calculateTotalBill();

        Payment payment = new Payment();

        int finalBill = payment.processPayment(bill);

        purchase.displayBill(customer, finalBill);
    }
}