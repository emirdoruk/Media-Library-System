package domain.models.users;
import domain.constants.UserRole;

public class UserFactory {
    private static int userCounter = 0;
    public static User createUser(String name, String email, String password, UserRole role){
        int id = userCounter++;
        switch (role){
            case DEFAULTUSER:
                return new DefaultUser(id, name, email, password);
            case LIBRARIAN:
                return new Librarian(id, name, email, password);
            case ADMIN:
                return new Admin(id, name, email, password);
            default: return null;
        }
    }
}