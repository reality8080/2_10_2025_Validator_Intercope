package hcmute.edu.vn.ck.Repository.ORDER;

import hcmute.edu.vn.ck.Entity.ORDER.OrderItem;
import hcmute.edu.vn.ck.Entity.ORDER.OrderItemCustomization;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface OrderItemCustomizationRepository extends MongoRepository<OrderItemCustomization, String> {
    List<OrderItemCustomization> findByItem(OrderItem item);
}
