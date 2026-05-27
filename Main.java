import domain.models.penalties.DamagePenalty;
import domain.models.penalties.OverduePenalty;
import infrastructure.data.Database;
import infrastructure.repositories.MediaRepository;
import infrastructure.repositories.TransactionRepository;
import infrastructure.repositories.UserRepository;
import presentation.Menu;
import service.*;

public class Main {
    public static void main(String[] args) {
        Database.initialize();

        UserRepository userRepo = UserRepository.getInstance();
        MediaRepository mediaRepo = MediaRepository.getInstance();
        TransactionRepository transRepo = TransactionRepository.getInstance();

        AuthenticationService authService = new AuthenticationService(userRepo);
        UserService userService = new UserService(userRepo, authService);
        MediaService mediaService = new MediaService(mediaRepo, authService);
        SearchService searchService = new SearchService(mediaRepo);
        PenaltyService penaltyService = new PenaltyService(new OverduePenalty(), new DamagePenalty());
        RentalService rentalService = new RentalService(mediaRepo, transRepo, authService, penaltyService);

        Menu menu = new Menu(authService, mediaService, rentalService, searchService, userService);
        menu.start();
    }
}