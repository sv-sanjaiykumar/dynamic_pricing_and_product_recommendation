package pricing;

import models.Product;
import models.User;

public class PricingService {
    private IPricingStrategy strategy;

    public PricingService(IPricingStrategy strategy) {
        this.strategy = strategy;
    }

    // Set a different strategy dynamically if needed
    public void setStrategy(IPricingStrategy strategy) {
        this.strategy = strategy;
    }

    public double getFinalPrice(Product product, User user) {
        return strategy.calculatePrice(product, user);
    }
}
