package models;

public class Product {
    private int id;
    private String name;
    private double basePrice;
    private int demandLevel;

    public Product(int id, String name, double basePrice, int demandLevel) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.demandLevel = demandLevel;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getDemandLevel() {
        return demandLevel;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setDemandLevel(int demandLevel) {
        this.demandLevel = demandLevel;
    }

    @Override
    public String toString() {
        return name + " (Base Price: ₹" + basePrice + ", Demand Level: " + demandLevel + ")";
    }
}
