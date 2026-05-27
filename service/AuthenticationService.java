package service;
import domain.constants.UserRole;
import domain.interfaces.IUserRepository;
import domain.models.users.User;
import domain.models.users.UserFactory;

public class AuthenticationService {
    private final IUserRepository userRepository;
    private User currentUser;

    public AuthenticationService(IUserRepository userRepository) {
        this.userRepository = userRepository;
        this.currentUser = null;
    }

    public void register(String name, String email, String password) {
        if (userRepository.findByEmail(email) != null) {throw new IllegalArgumentException("ENTER NON-USED E-MAIL");}
        if (password == null) {throw new IllegalArgumentException("ENTER A PASSWORD");}

        User newUser = UserFactory.createUser(name, email, password, UserRole.DEFAULTUSER);
        userRepository.add(newUser);
    }

    public User login(String email, String password) {
        if (isLoggedIn()) {throw new IllegalStateException("AN ACCOUNT ALREADY ACTIVE");}

        User foundUser = userRepository.findByEmail(email);
        if (foundUser != null && foundUser.getPassword().equals(password)) {
            this.currentUser = foundUser;
            return this.currentUser;
        }

        throw new IllegalArgumentException("E-MAIL AND PASSWORD ARE NOT MATCHING");
    }

    public void logout() {
        if (this.currentUser == null) {throw new IllegalStateException("NO ACTIVE ACCOUNT TO LOG OUT");}
        this.currentUser = null;
    }

    public User getCurrentUser() {
        return this.currentUser;
    }

    public boolean isLoggedIn() {
        return this.currentUser != null;
    }
}