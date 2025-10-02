package hcmute.edu.vn.ck.Repository.PRODUCT;

import hcmute.edu.vn.ck.Entity.PRODUCT.Category;
import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByCategory(Category category);
    List<Product> findByIsAvailable(boolean isAvailable);
    List<Product> findByNameContainingIgnoreCase(String name);
}
