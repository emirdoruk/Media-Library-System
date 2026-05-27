package presentation;

import domain.constants.MediaStatus;
import domain.constants.MediaType;
import domain.constants.UserRole;
import domain.models.medias.Media;
import domain.models.users.User;
import service.*;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private final AuthenticationService authService;
    private final MediaService mediaService;
    private final RentalService rentalService;
    private final SearchService searchService;
    private final UserService userService;
    private final ConsolePrinter printer;
    private final Scanner scanner;

    public Menu(AuthenticationService authService, MediaService mediaService, RentalService rentalService, SearchService searchService, UserService userService) {
        this.authService = authService;
        this.mediaService = mediaService;
        this.rentalService = rentalService;
        this.searchService = searchService;
        this.userService = userService;
        this.printer = new ConsolePrinter();
        this.scanner = new Scanner(System.in);
    }

    private void waitForEnter() {
        System.out.print("\nPress ENTER to continue...");
        scanner.nextLine();
    }

    public void start() {
        boolean running = true;
        while (running) {
            for (int i = 0; i < 20; i++) System.out.println();;
            System.out.print(printer.getWelcomeScreen());
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    handleLogin();
                    break;
                case "2":
                    handleRegister();
                    break;
                case "3":
                    guestMenuLoop();
                    break;
                case "0":
                    for (int i = 0; i < 20; i++) System.out.println();;
                    System.out.print(printer.getMessage("Exiting the system. Goodbye!"));
                    running = false;
                    break;
                default:
                    System.out.print(printer.getError("Invalid choice. Please try again."));
                    waitForEnter();
            }
        }
    }

    private void handleLogin() {
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();
        try {
            User user = authService.login(email, password);
            System.out.print(printer.getMessage("Login successful!"));
            waitForEnter();
            if (user.getUserRole() == UserRole.DEFAULTUSER) defaultUserMenuLoop(user);
            else if (user.getUserRole() == UserRole.LIBRARIAN) librarianMenuLoop(user);
            else if (user.getUserRole() == UserRole.ADMIN) adminMenuLoop(user);
        }
        catch (Exception e) {
            System.out.print(printer.getError(e.getMessage()));
            waitForEnter();
        }
    }

    private void handleRegister() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();
        try {
            authService.register(name, email, password);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Registration successful! You can now login."));
        }
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void guestMenuLoop() {
        boolean guestRunning = true;
        while (guestRunning) {
            for (int i = 0; i < 20; i++) System.out.println();;
            System.out.print(printer.getGuestMenu());
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    List<Media> allAvailable = searchService.getAllAvailableMedias();
                    for (int i = 0; i < 20; i++) System.out.println();;
                    System.out.print(printer.getMediaTable(searchService.sortByID(allAvailable)));
                    waitForEnter();
                    break;
                case "2":
                    searchMenuLoop(false);
                    break;
                case "3":
                    handleLogin();
                    break;
                case "4":
                    handleRegister();
                    break;
                case "0":
                    guestRunning = false;
                    break;
                default:
                    System.out.print(printer.getError("Invalid choice."));
                    waitForEnter();
            }
        }
    }

    private void searchMenuLoop(boolean includeAllMedias) {
        List<Media> currentList = includeAllMedias ? searchService.searchByName(searchService.getAllAvailableMedias(), "") : searchService.getAllAvailableMedias();
        boolean searching = true;
        while (searching) {
            for (int i = 0; i < 20; i++) System.out.println();
            System.out.print(printer.getSearchMenu());
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        currentList = includeAllMedias ? searchService.searchByName(searchService.getAllAvailableMedias(), "") : searchService.getAllAvailableMedias();
                        System.out.print(printer.getMediaTable(currentList));
                        break;
                    case "2":
                        System.out.print("Enter keyword: ");
                        String keyword = scanner.nextLine().trim();
                        currentList = searchService.searchByName(currentList, keyword);
                        System.out.print(printer.getMediaTable(currentList));
                        break;
                    case "3":
                        System.out.print("Enter Type (BOOK, FILM, GAME, ALBUM): ");
                        MediaType type = MediaType.valueOf(scanner.nextLine().trim().toUpperCase());
                        currentList = searchService.filterByType(currentList, type);
                        System.out.print(printer.getMediaTable(currentList));
                        break;
                    case "4":
                        System.out.print("Enter Genre (e.g., Sci-Fi, Action): ");
                        String genre = scanner.nextLine().trim();
                        currentList = searchService.filterByGenre(currentList, genre);
                        System.out.print(printer.getMediaTable(currentList));
                        break;
                    case "5":
                        System.out.print("Enter Year: ");
                        int year = Integer.parseInt(scanner.nextLine().trim());
                        currentList = searchService.filterByYear(currentList, year);
                        System.out.print(printer.getMediaTable(currentList));
                        break;
                    case "6":
                        System.out.print("Sort by (1: Name, 2: Score, 3: Year, 4: ID): ");
                        String sortChoice = scanner.nextLine().trim();
                        if (sortChoice.equals("1")) currentList = searchService.sortByName(currentList);
                        else if (sortChoice.equals("2")) currentList = searchService.sortByScore(currentList);
                        else if (sortChoice.equals("3")) currentList = searchService.sortByYear(currentList);
                        else if (sortChoice.equals("4")) currentList = searchService.sortByID(currentList);
                        System.out.print(printer.getMediaTable(currentList));
                        break;
                    case "0":
                        searching = false;
                        break;
                    default:
                        System.out.print(printer.getError("Invalid choice."));
                        waitForEnter();
                }
            }
            catch (Exception e) {
                System.out.print(printer.getError("Invalid input for filtering."));
                waitForEnter();
            }
        }
    }

    private void defaultUserMenuLoop(User user) {
        boolean userRunning = true;
        while (userRunning) {
            for (int i = 0; i < 20; i++) System.out.println();;
            int activeRentals = 0;
            try { activeRentals = rentalService.getActiveRentalsForCurrentUser().size(); } catch (Exception ignored) {}
            System.out.print(printer.getUserMenu(activeRentals));
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    searchMenuLoop(false);
                    break;
                case "2":
                    handleRent();
                    break;
                case "3":
                    handleRequestReturn();
                    break;
                case "4":
                    handleRate();
                    break;
                case "5":
                    handleViewActiveRentals();
                    break;
                case "0":
                    authService.logout();
                    userRunning = false;
                    break;
                default:
                    System.out.print(printer.getError("Invalid choice."));
                    waitForEnter();
            }
        }
    }

    private void handleRent() {
        try {
            System.out.print("Enter Media ID to Rent: ");
            int mediaId = Integer.parseInt(scanner.nextLine().trim());
            rentalService.rentMedia(mediaId);
            infrastructure.data.Database.saveAll();
        }
        catch (NumberFormatException e) {System.out.print(printer.getError("Please enter a valid numeric ID."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleRequestReturn() {
        handleViewActiveRentals();
        try {
            System.out.print("Enter Media ID to Return: ");
            int mediaId = Integer.parseInt(scanner.nextLine().trim());
            rentalService.requestReturn(mediaId);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Return requested successfully."));
        }
        catch (NumberFormatException e) {System.out.print(printer.getError("Please enter a valid numeric ID."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleRate() {
        try {
            System.out.print("Enter Media ID to Rate: ");
            int mediaId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Score (0.5 to 5.0): ");
            double score = Double.parseDouble(scanner.nextLine().trim());
            mediaService.rateMedia(mediaId, score);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Thank you for your rating!"));
        }
        catch (NumberFormatException e) {System.out.print(printer.getError("Please enter valid numbers."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleViewActiveRentals() {
        for (int i = 0; i < 20; i++) System.out.println();;
        try {
            List<String> rentals = rentalService.getActiveRentalsForCurrentUser();
            System.out.println("==================================================");
            System.out.println("               MY ACTIVE RENTALS");
            System.out.println("==================================================");
            if (rentals.isEmpty())
                System.out.println("You have no active rentals.");
            else
                for (String r : rentals) System.out.println("- " + r);
            System.out.println("==================================================");
        }
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void librarianMenuLoop(User user) {
        boolean libRunning = true;
        while (libRunning) {
            for (int i = 0; i < 20; i++) System.out.println();;
            System.out.print(printer.getLibrarianMenu());
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    searchMenuLoop(true);
                    break;
                case "2":
                    handleAddMedia();
                    break;
                case "3":
                    handleApproveReturn();
                    break;
                case "4":
                    handleRemoveMedia();
                    break;
                case "5":
                    handleUpdateStatus();
                    break;
                case "0":
                    authService.logout();
                    libRunning = false;
                    break;
                default:
                    System.out.print(printer.getError("Invalid choice."));
                    waitForEnter();
            }
        }
    }

    private void handleAddMedia() {
        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter Year: ");
            int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter Score (e.g., 4.5): ");
            double score = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Enter Genres (separated by pipe '|' e.g., Sci-Fi|Action): ");
            List<String> genres = new java.util.ArrayList<>(java.util.Arrays.asList(scanner.nextLine().trim().split("\\|")));
            System.out.print("Enter Extra Info (Author/Director/Artist) [Leave empty for GAME]: ");
            String extra = scanner.nextLine().trim();
            System.out.print("Enter Type (BOOK, FILM, GAME, ALBUM): ");
            MediaType type = MediaType.valueOf(scanner.nextLine().trim().toUpperCase());
            mediaService.addMedia(name, year, score, genres, extra, type);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Media successfully added to the system."));
        }
        catch (IllegalArgumentException e) {System.out.print(printer.getError("Invalid input type or format."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleApproveReturn() {
        try {
            System.out.println("\n--- APPROVE PENDING RETURNS ---");
            System.out.print("Enter PENDING Media ID: ");
            int mediaId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Inspection - Is the media damaged? (Y/N): ");
            String damagedInput = scanner.nextLine().trim().toUpperCase();
            boolean isDamaged = damagedInput.equals("Y");
            double penalty = rentalService.approveReturn(mediaId, isDamaged);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Return approved. Media is now available/damaged."));
            if (penalty > 0) {
                System.out.print(printer.getError("USER PENALTY GENERATED: $" + penalty));
                System.out.print(printer.getMessage("Please collect the penalty fee from the user."));
            }
        }
        catch (NumberFormatException e) {System.out.print(printer.getError("Please enter a valid numeric ID."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleRemoveMedia() {
        try {
            System.out.print("Enter Media ID to Remove: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            mediaService.removeMedia(id);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Media successfully removed."));
        }
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleUpdateStatus() {
        try {
            System.out.print("Enter Media ID to Update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter New Status (AVAILABLE, RENTED, DAMAGED): ");
            MediaStatus newStatus = MediaStatus.valueOf(scanner.nextLine().trim().toUpperCase());
            mediaService.updateMediaStatus(id, newStatus);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("Media status updated successfully."));
        }
        catch (IllegalArgumentException e) {System.out.print(printer.getError("Invalid status entered."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void adminMenuLoop(User user) {
        boolean adminRunning = true;
        while (adminRunning) {
            for (int i = 0; i < 20; i++) System.out.println();;
            System.out.print(printer.getAdminMenu());
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    searchMenuLoop(true);
                    break;
                case "2":
                    try {
                        for (int i = 0; i < 20; i++) System.out.println();;
                        List<User> users = userService.getAllUsers();
                        System.out.print(printer.getUserTable(users));
                    }
                    catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
                    waitForEnter();
                    break;
                case "3":
                    handleChangeUserRole();
                    break;
                case "4":
                    handleDeleteUser();
                    break;
                case "0":
                    authService.logout();
                    adminRunning = false;
                    break;
                default:
                    System.out.print(printer.getError("Invalid choice."));
                    waitForEnter();
            }
        }
    }

    private void handleChangeUserRole() {
        try {
            System.out.print("Enter User ID to Change Role: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Enter New Role (DEFAULTUSER, LIBRARIAN, ADMIN): ");
            UserRole newRole = UserRole.valueOf(scanner.nextLine().trim().toUpperCase());
            userService.changeUserRole(id, newRole);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("User role updated successfully."));
        }
        catch (IllegalArgumentException e) {System.out.print(printer.getError("Invalid role or input format."));}
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

    private void handleDeleteUser() {
        try {
            System.out.print("Enter User ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            userService.removeUser(id);
            infrastructure.data.Database.saveAll();
            System.out.print(printer.getMessage("User successfully deleted from the system."));
        }
        catch (Exception e) {System.out.print(printer.getError(e.getMessage()));}
        waitForEnter();
    }

}