package domain.models.users;
import domain.constants.UserRole;

public class DefaultUser extends User {
    public DefaultUser(int id, String name, String email, String password) {
        super(id, name, email, password, UserRole.DEFAULTUSER);
    }
}
