package presentation;
import domain.models.medias.Media;
import domain.models.users.User;
import java.util.*;

public class ConsolePrinter {
    public String getWelcomeScreen() {
        return "\n==================================================\n" +
                "           WELCOME TO THE LIBRARY SYSTEM\n" +
                "==================================================\n" +
                "1. Login\n" +
                "2. Register\n" +
                "3. Continue as Guest\n" +
                "0. Exit\n" +
                "==================================================\n" +
                "Please select an option: ";
    }

    public String getGuestMenu() {
        return "\n==================================================\n" +
                "                   GUEST MENU\n" +
                "==================================================\n" +
                "1. Browse All Available Media\n" +
                "2. Search & Filter Media\n" +
                "3. Login (To Rent or Rate)\n" +
                "4. Register (To Rent or Rate)\n" +
                "0. Exit\n" +
                "==================================================\n" +
                "Please select an option: ";
    }

    public String getUserMenu(int activeRentalCount) {
        return "\n==================================================\n" +
                "                    USER MENU\n" +
                "==================================================\n" +
                "[!] You have " + activeRentalCount + " active rental(s).\n" +
                "--------------------------------------------------\n" +
                "1. Browse & Search Media\n" +
                "2. Rent a Media\n" +
                "3. Return a Media\n" +
                "4. Rate a Media\n" +
                "5. View My Active Rentals & Due Dates\n" +
                "0. Logout\n" +
                "==================================================\n" +
                "Please select an option: ";
    }

    public String getLibrarianMenu() {
        return "\n==================================================\n" +
                "                  LIBRARIAN MENU\n" +
                "==================================================\n" +
                "1. Browse & Search All Media\n" +
                "2. Add New Media\n" +
                "3. Check Pending Returns\n" +
                "4. Remove Media\n" +
                "5. Update Media Status\n" +
                "0. Logout\n" +
                "==================================================\n" +
                "Please select an option: ";
    }

    public String getAdminMenu() {
        return "\n==================================================\n" +
                "                   ADMIN MENU\n" +
                "==================================================\n" +
                "1. Media Management\n" +
                "2. View All Users\n" +
                "3. Change User Role\n" +
                "4. Delete User\n" +
                "0. Logout\n" +
                "==================================================\n" +
                "Please select an option: ";
    }

    public String getSearchMenu() {
        return "\n==================================================\n" +
                "                  SEARCH & FILTER\n" +
                "==================================================\n" +
                "1. Show all Media\n" +
                "2. Search by Name\n" +
                "3. Filter by Type (BOOK, FILM, GAME, ALBUM)\n" +
                "4. Filter by Genre\n" +
                "5. Filter by Year\n" +
                "6. Sort Results (Name, Score, Year, ID)\n" +
                "0. Back to Main Menu\n" +
                "==================================================\n" +
                "Select an option: ";
    }

    public String getMediaTable(List<Media> mediaList) {
        String result = "\n--------------------------------------------------------------------------------\n" +
                String.format("%-5s | %-6s | %-30s | %-4s | %-5s | %-10s\n", "ID", "TYPE", "NAME", "YEAR", "SCORE", "STATUS") +
                "--------------------------------------------------------------------------------\n";

        if (mediaList == null || mediaList.isEmpty()) {
            result += "No media found matching the criteria.\n";
        } else {
            for (Media m : mediaList) {
                String displayName = m.getName();
                if (displayName.length() > 30) {
                    displayName = displayName.substring(0, 27) + "...";
                }
                result += String.format("%-5d | %-6s | %-30s | %-4d | %-5.1f | %-10s\n",
                        m.getId(), m.getMediaType(), displayName, m.getYear(), m.getScore(), m.getMediaStatus());
            }
        }
        result += "--------------------------------------------------------------------------------\n";
        return result;
    }

    public String getUserTable(List<User> userList) {
        String result = "\n--------------------------------------------------------------------------------\n" +
                String.format("%-5s | %-20s | %-25s | %-12s | %-10s\n", "ID", "NAME", "EMAIL", "ROLE", "RENTALS") +
                "--------------------------------------------------------------------------------\n";

        if (userList == null || userList.isEmpty()) {
            result += "No users found.\n";
        } else {
            for (User u : userList) {
                String displayName = u.getName();
                if (displayName.length() > 20) {
                    displayName = displayName.substring(0, 17) + "...";
                }
                result += String.format("%-5d | %-20s | %-25s | %-12s | %-10d\n",
                        u.getId(), displayName, u.getEmail(), u.getUserRole(), u.getRentalCount());
            }
        }
        result += "--------------------------------------------------------------------------------\n";
        return result;
    }

    public String getMessage(String message) {
        return ">>> " + message + "\n";
    }

    public String getError(String errorMessage) {
        return "[!] ERROR: " + errorMessage + "\n";
    }
}