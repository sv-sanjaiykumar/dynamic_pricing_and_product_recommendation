package models;

import java.util.List;
import java.util.ArrayList;

public class DataProvider {

    // Returns a list of 30 sample products
    public static List<Product> getProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", 50000, 8));
        products.add(new Product(2, "Phone", 30000, 6));
        products.add(new Product(3, "Headphones", 2000, 4));
        products.add(new Product(4, "Smartwatch", 8000, 7));
        products.add(new Product(5, "Keyboard", 1500, 3));
        products.add(new Product(6, "Mouse", 1000, 5));
        products.add(new Product(7, "Monitor", 12000, 6));
        products.add(new Product(8, "Tablet", 25000, 7));
        products.add(new Product(9, "Printer", 6000, 4));
        products.add(new Product(10, "Speaker", 3500, 5));
        products.add(new Product(11, "Webcam", 2500, 4));
        products.add(new Product(12, "Router", 4000, 6));
        products.add(new Product(13, "SSD", 7000, 8));
        products.add(new Product(14, "HDD", 5000, 5));
        products.add(new Product(15, "Graphics Card", 25000, 9));
        products.add(new Product(16, "Motherboard", 15000, 6));
        products.add(new Product(17, "Power Supply", 6000, 4));
        products.add(new Product(18, "Cooling Fan", 1200, 3));
        products.add(new Product(19, "VR Headset", 30000, 7));
        products.add(new Product(20, "Game Controller", 4000, 5));
        products.add(new Product(21, "Smart Light", 2000, 3));
        products.add(new Product(22, "Smart Doorbell", 5000, 4));
        products.add(new Product(23, "Fitness Band", 3500, 6));
        products.add(new Product(24, "Drone", 45000, 8));
        products.add(new Product(25, "Projector", 30000, 7));
        products.add(new Product(26, "Camera", 35000, 7));
        products.add(new Product(27, "Microphone", 5000, 5));
        products.add(new Product(28, "External HDD", 6000, 6));
        products.add(new Product(29, "USB Drive", 800, 3));
        products.add(new Product(30, "Charger", 1200, 4));
        return products;
    }

    // Returns a list of 10 sample users with purchased product IDs
    public static List<User> getUsers() {
        List<User> users = new ArrayList<>();
        users.add(new User(1, "Sanjai", List.of(1, 2, 3, 5, 7)));
        users.add(new User(2, "Kumar", List.of(2, 4, 6, 8, 10)));
        users.add(new User(3, "Anish", List.of(1, 3, 9, 12, 14)));
        users.add(new User(4, "Ravi", List.of(5, 6, 7, 8, 9)));
        users.add(new User(5, "Neha", List.of(11, 12, 13, 15, 16)));
        users.add(new User(6, "Priya", List.of(17, 18, 19, 20, 21)));
        users.add(new User(7, "Amit", List.of(22, 23, 24, 25, 26)));
        users.add(new User(8, "Rahul", List.of(1, 4, 7, 10, 13)));
        users.add(new User(9, "Sneha", List.of(2, 5, 8, 11, 14)));
        users.add(new User(10, "Vikram", List.of(3, 6, 9, 12, 15)));
        return users;
    }
}
