package infrastructure.repositories;
import domain.interfaces.IUserRepository;
import domain.models.users.User;
import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IUserRepository {
    private static UserRepository instance;
    private List<User> userList;

    private UserRepository() {
        this.userList = new ArrayList<>();
    }

    public static UserRepository getInstance() {
        if (instance == null) {
            instance = new UserRepository();
        }
        return instance;
    }

    public void add(User user) {
        userList.add(user);
    }

    public void delete(int id) {
        userList.removeIf(user -> user.getId() == id);
    }

    public void update(User updatedUser) {
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getId() == updatedUser.getId()) {
                userList.set(i, updatedUser);
                return;
            }
        }
    }

    public User findById(int id) {
        for (User user : userList) {
            if (user.getId() == id) return user;
        }
        return null;
    }

    public User findByEmail(String email) {
        for (User user : userList) {
            if (user.getEmail().equalsIgnoreCase(email)) return user;
        }
        return null;
    }

    public List<User> getAll() {
        return userList;
    }
}