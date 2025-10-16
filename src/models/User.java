package models;

import java.util.List;

public class User {
    private int id;
    private String name;
    private List<Integer> purchasedProducts; // store Product IDs for simplicity

    public User(int id, String name, List<Integer> purchasedProducts) {
        this.id = id;
        this.name = name;
        this.purchasedProducts = purchasedProducts;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getPurchasedProducts() {
        return purchasedProducts;
    }

    @Override
    public String toString() {
        return name + " (Purchased Products: " + purchasedProducts + ")";
    }
}
