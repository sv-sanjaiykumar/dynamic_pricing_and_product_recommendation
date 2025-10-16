package pricing;

import models.Product;
import models.User;

public interface IPricingStrategy {
    double calculatePrice(Product product, User user);
}
