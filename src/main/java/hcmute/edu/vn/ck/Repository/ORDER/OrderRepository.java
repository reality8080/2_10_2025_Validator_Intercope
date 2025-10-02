package hcmute.edu.vn.ck.Repository.ORDER;

import hcmute.edu.vn.ck.Entity.ORDER.Order;
import hcmute.edu.vn.ck.Entity.USER.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends MongoRepository<Order, String> {
    List<Order> findByUser(User user);
    List<Order> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}
