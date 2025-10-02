package hcmute.edu.vn.ck.Service;

import hcmute.edu.vn.ck.Entity.USER.User;
import hcmute.edu.vn.ck.Entity.USER.UserProfile;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    UserProfile createUserProfile(String userId, UserProfile profile);
    Optional<User> getUserById(String userId);
    Optional<UserProfile> getUserProfileByUserId(String userId);
    User updateUser(String userId, User user);
    void deleteUser(String userId);
    Optional<User> authenticate(String username, String password);
    List<User> getAllUsers();
}