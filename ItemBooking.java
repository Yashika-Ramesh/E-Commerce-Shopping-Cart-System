package oops.e_commerce_new;

public class ItemBooking {

    private String itemName;
    private int quantity;
    private int price;

    public ItemBooking(String itemName, int quantity, int price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getPrice() {
        return price;
    }
}
