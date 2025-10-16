package app;

import java.util.List;
import java.util.Scanner;

import models.DataProvider;
import models.Product;
import models.User;
import pricing.PricingService;
import pricing.DemandBasedPricing;
import recommendation.RecommendationService;
import recommendation.UserBasedCF;

public class Main {
    public static void main(String[] args) {
        // --- Load static data ---
        List<Product> products = DataProvider.getProducts();
        List<User> users = DataProvider.getUsers();

        // --- Initialize services ---
        PricingService pricingService = new PricingService(new DemandBasedPricing());
        RecommendationService recommender = new RecommendationService(new UserBasedCF());

        Scanner sc = new Scanner(System.in);

        // --- Select user ---
        System.out.println("Select User:");
        for (User u : users) {
            System.out.println(u.getId() + ". " + u.getName());
        }
        int userChoice = sc.nextInt();
        User currentUser = users.stream()
                .filter(u -> u.getId() == userChoice)
                .findFirst()
                .orElse(users.get(0));

        int choice = 0;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. View Products with Dynamic Prices");
            System.out.println("2. View Recommended Products");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n=== Products with Dynamic Prices ===");
                    for (Product p : products) {
                        double price = pricingService.getFinalPrice(p, currentUser);
                        System.out.println(p.getName() + " → ₹" + price);
                    }
                    break;
                case 2:
                    System.out.println("\n=== Recommended Products for " + currentUser.getName() + " ===");
                    List<Product> recommended = recommender.getRecommendations(currentUser, users, products);
                    if (recommended.isEmpty()) {
                        System.out.println("No recommendations available.");
                    } else {
                        for (Product p : recommended) {
                            System.out.println(p.getName());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
