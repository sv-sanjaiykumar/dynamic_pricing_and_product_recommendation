package pricing;

import models.Product;
import models.User;

public class DemandBasedPricing implements IPricingStrategy {

    @Override
    public double calculatePrice(Product product, User user) {
        // Simple formula: base price + (demandLevel * 100)
        double newPrice = product.getBasePrice() + (product.getDemandLevel() * 100);
        return newPrice;
    }
}
