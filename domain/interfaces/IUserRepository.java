package domain.interfaces;
import domain.models.users.User;
import java.util.*;

public interface IUserRepository {
    void add(User user);
    void delete(int id);
    void update(User user);
    User findById(int id);
    User findByEmail(String email);
    List<User> getAll();
}