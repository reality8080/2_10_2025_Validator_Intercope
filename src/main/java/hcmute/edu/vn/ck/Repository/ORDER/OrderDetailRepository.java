package hcmute.edu.vn.ck.Repository.ORDER;

import hcmute.edu.vn.ck.Entity.ORDER.Order;
import hcmute.edu.vn.ck.Entity.ORDER.OrderDetail;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface OrderDetailRepository extends MongoRepository<OrderDetail, String> {
    Optional<OrderDetail> findByOrder(Order order);
    List<OrderDetail> findByStatus(String status);
}
