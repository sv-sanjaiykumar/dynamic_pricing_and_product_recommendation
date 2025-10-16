package recommendation;

import models.Product;
import models.User;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

public class UserBasedCF implements IRecommendationEngine {

    @Override
    public List<Product> recommend(User user, List<User> allUsers, List<Product> allProducts) {
        Set<Integer> recommendedProductIds = new HashSet<>();

        for (User u : allUsers) {
            if (!u.equals(user)) {
                // Check if they have common purchased products
                for (Integer pid : u.getPurchasedProducts()) {
                    if (!user.getPurchasedProducts().contains(pid)) {
                        recommendedProductIds.add(pid);
                    }
                }
            }
        }

        // Filter product list by recommended IDs
        List<Product> recommendations = allProducts.stream()
                .filter(p -> recommendedProductIds.contains(p.getId()))
                .collect(Collectors.toList());

        return recommendations;
    }
}
