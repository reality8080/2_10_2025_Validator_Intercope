package hcmute.edu.vn.ck.Repository.ORDER;

import hcmute.edu.vn.ck.Entity.ORDER.Order;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItem;
import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderItemRepository extends MongoRepository<OrderItem, String> {
    List<OrderItem> findByOrder(Order order);
    List<OrderItem> findByProduct(Product product);
}
