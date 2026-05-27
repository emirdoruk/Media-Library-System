package service;
import domain.constants.UserRole;
import domain.interfaces.IUserRepository;
import domain.models.users.User;
import java.util.*;

public class UserService {
    private final IUserRepository userRepository;
    private final AuthenticationService authService;

    public UserService(IUserRepository userRepository, AuthenticationService authService) {
        this.userRepository = userRepository;
        this.authService = authService;
    }

    private void checkUserRole(UserRole... allowedRoles) {
        if (!authService.isLoggedIn()) {throw new IllegalStateException("PLEASE LOGIN");}
        User currentUser = authService.getCurrentUser();

        for (UserRole role : allowedRoles)
            if (currentUser.getUserRole() == role)
                return;

        throw new SecurityException("CANNOT DO IT");
    }

    public List<User> getAllUsers() {
        checkUserRole(UserRole.ADMIN);
        return userRepository.getAll();
    }

    public void changeUserRole(int targetUserId, UserRole newRole) {
        checkUserRole(UserRole.ADMIN);
        User targetUser = userRepository.findById(targetUserId);
        if (targetUser == null) {throw new IllegalArgumentException("NO USER WITH THIS ID");}
        if (targetUser.getId() == authService.getCurrentUser().getId() && newRole != UserRole.ADMIN) {throw new IllegalStateException("CANNOT CHANGE YOUR ROLE");}

        targetUser.setUserRole(newRole);
        userRepository.update(targetUser);
        System.out.println(targetUser.getId() + " is " + newRole);
    }

    public void removeUser(int targetUserId) {
        checkUserRole(UserRole.ADMIN);
        User targetUser = userRepository.findById(targetUserId);
        if (targetUser == null) {throw new IllegalArgumentException("NO USER WITH THIS ID");}
        if (targetUser.getId() == authService.getCurrentUser().getId()) {throw new IllegalStateException("CANNOT REMOVE YOURSELF");}
        if (targetUser.getRentalCount() > 0 || targetUser.getPenaltyCount() > 0) {throw new IllegalStateException("CANNOT REMOVE USERS HAVE RENTED MEDIAS");}

        userRepository.delete(targetUserId);
        System.out.println();
    }
}