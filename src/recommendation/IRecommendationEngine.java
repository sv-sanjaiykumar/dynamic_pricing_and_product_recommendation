package recommendation;

import models.Product;
import models.User;
import java.util.List;

public interface IRecommendationEngine {
    List<Product> recommend(User user, List<User> allUsers, List<Product> allProducts);
}
