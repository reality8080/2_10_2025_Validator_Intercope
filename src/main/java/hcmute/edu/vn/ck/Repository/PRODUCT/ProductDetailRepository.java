package hcmute.edu.vn.ck.Repository.PRODUCT;

import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import hcmute.edu.vn.ck.Entity.PRODUCT.ProductDetail;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ProductDetailRepository extends MongoRepository<ProductDetail, String> {
    Optional<ProductDetail> findByProduct(Product product);
}
