package hcmute.edu.vn.ck.Repository.PRODUCT;

import hcmute.edu.vn.ck.Entity.PRODUCT.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CategoryRepository extends MongoRepository<Category, String> {
    Optional<Category> findByName(String name);
}
