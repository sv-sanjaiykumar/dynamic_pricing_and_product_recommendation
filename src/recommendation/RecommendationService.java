package recommendation;

import models.Product;
import models.User;
import java.util.List;

public class RecommendationService {
    private IRecommendationEngine engine;

    public RecommendationService(IRecommendationEngine engine) {
        this.engine = engine;
    }

    public void setEngine(IRecommendationEngine engine) {
        this.engine = engine;
    }

    public List<Product> getRecommendations(User user, List<User> allUsers, List<Product> allProducts) {
        return engine.recommend(user, allUsers, allProducts);
    }
}
