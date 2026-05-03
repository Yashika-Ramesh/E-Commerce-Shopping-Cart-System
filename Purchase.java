package oops.e_commerce_new;
import java.util.ArrayList;
import java.util.List;

public class Purchase {

    private List<ItemBooking> orders = new ArrayList<>();


    public void addToCart(String itemName, int quantity, int unitPrice) {

        int totalPrice = quantity * unitPrice;

        ItemBooking item = new ItemBooking(itemName, quantity, totalPrice);

        orders.add(item);
    }

    public int calculateTotalBill() {

        int total = 0;

        for (ItemBooking item : orders) {
            total += item.getPrice();
        }

        return total;
    }

    public void displayBill(Customer customer, int finalBill) {

        System.out.println("\n------------------------------------------------------");
        System.out.println("                 Yashika Electronics");
        System.out.println("------------------------------------------------------");

        System.out.println("Customer Id   : " + customer.getCustId());
        System.out.println("Customer Name : " + customer.getName());

        System.out.println("------------------------------------------------------");

        System.out.printf("%-15s %-10s %-10s%n", "Product", "Quantity", "Price");

        for (ItemBooking item : orders) {
            System.out.printf("%-15s %-10d %-10d%n",
                    item.getItemName(),
                    item.getQuantity(),
                    item.getPrice());
        }

        System.out.println("------------------------------------------------------");
        System.out.println("Total Bill : " + finalBill);
        System.out.println("------------------------------------------------------");
        System.out.println("    Thankyou for shopping with us, Visit again !");
        System.out.println("------------------------------------------------------");
    }

    public List<ItemBooking> getOrders() {
        return this.orders; 
    }
}