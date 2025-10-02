package hcmute.edu.vn.ck.Repository.USER;

import hcmute.edu.vn.ck.Entity.USER.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
