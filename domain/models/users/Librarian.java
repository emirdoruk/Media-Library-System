package domain.models.users;
import domain.constants.UserRole;

public class Librarian extends User {
    public Librarian(int id, String name, String email, String password) {
        super(id, name, email, password, UserRole.LIBRARIAN);
    }
}