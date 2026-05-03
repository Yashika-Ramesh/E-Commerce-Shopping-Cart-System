package oops.e_commerce_new;

public class Customer {

    private int custId;
    private String name;
    private String email;
    private Purchase purchase = new Purchase();

    public Customer(int custId, String name, String email) {
        this.custId = custId;
        this.name = name;
        this.email = email;
    }


    public Purchase getPurchase() {
        return purchase;
    }

    public int getCustId() {
        return custId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}