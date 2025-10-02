package hcmute.edu.vn.ck.Repository.USER;

import hcmute.edu.vn.ck.Entity.USER.User;
import hcmute.edu.vn.ck.Entity.USER.UserProfile;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserProfileRepository extends MongoRepository<UserProfile, String> {
    Optional<UserProfile> findByUser(User user);
    Optional<UserProfile> findByPhone(String phone);
}
