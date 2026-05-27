package infrastructure.data;

import domain.constants.MediaStatus;
import domain.constants.MediaType;
import domain.constants.UserRole;
import domain.models.Transaction;
import domain.models.medias.Media;
import domain.models.medias.MediaFactory;
import domain.models.users.User;
import domain.models.users.UserFactory;
import infrastructure.repositories.MediaRepository;
import infrastructure.repositories.TransactionRepository;
import infrastructure.repositories.UserRepository;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class Database {
    private static String userPath = "src/infrastructure/data/UserData.csv";
    private static String mediaPath = "src/infrastructure/data/MediaData.csv";
    private static String transactionPath = "src/infrastructure/data/TransactionData.csv";


    public static void initialize() {
        loadUsersFromCSV(userPath);
        loadMediasFromCSV(mediaPath);
        loadTransactionsFromCSV(transactionPath);
    }

    private static void loadUsersFromCSV(String filePath) {
        UserRepository userRepository = UserRepository.getInstance();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 4) {
                    User newUser = UserFactory.createUser(values[0].trim(), values[1].trim(), values[2].trim(), UserRole.valueOf(values[3].trim().toUpperCase()));
                    if (newUser != null) userRepository.add(newUser);
                }
            }
        } catch (Exception e) {System.err.println("ERROR: Could not read " + filePath);}
    }

    private static void loadMediasFromCSV(String filePath) {
        MediaRepository mediaRepository = MediaRepository.getInstance();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",", -1);
                if (values.length == 6) {
                    List<String> genres = new ArrayList<>(Arrays.asList(values[3].split("\\|")));
                    Media newMedia = MediaFactory.createMedia(values[0].trim(), Integer.parseInt(values[1].trim()), Double.parseDouble(values[2].trim()), genres, values[4].trim(), MediaType.valueOf(values[5].trim().toUpperCase()));
                    if (newMedia != null) mediaRepository.add(newMedia);
                }
            }
        } catch (Exception e) {System.err.println("ERROR: Could not read " + filePath);}
    }

    private static void loadTransactionsFromCSV(String filePath) {
        TransactionRepository transactionRepository = TransactionRepository.getInstance();
        UserRepository userRepository = UserRepository.getInstance();
        MediaRepository mediaRepository = MediaRepository.getInstance();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 5) {
                    int id = Integer.parseInt(values[0].trim());
                    int userId = Integer.parseInt(values[1].trim());
                    int mediaId = Integer.parseInt(values[2].trim());
                    LocalDate rentDate = LocalDate.parse(values[3].trim());
                    LocalDate dueDate = LocalDate.parse(values[4].trim());
                    Transaction transaction = new Transaction(id, userId, mediaId);
                    transaction.setRentDate(rentDate);
                    transaction.setDueDate(dueDate);
                    transactionRepository.add(transaction);
                    Media media = mediaRepository.findById(mediaId);
                    if (media != null) {
                        media.setMediaStatus(MediaStatus.RENTED);
                        mediaRepository.update(media);
                    }
                    User user = userRepository.findById(userId);
                    if (user != null) {
                        user.increaseRentalCount();
                        userRepository.update(user);
                    }
                }
            }
        } catch (Exception e) {System.err.println("ERROR: Could not read " + filePath);}
    }

    public static void saveAll() {
        saveUsersToCSV(userPath);
        saveMediasToCSV(mediaPath);
        saveTransactionsToCSV(transactionPath);
    }

    private static void saveUsersToCSV(String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("Name,Email,Password,Role\n");
            for (User user : UserRepository.getInstance().getAll())
                bw.write(user.getName() + "," + user.getEmail() + "," + user.getPassword() + "," + user.getUserRole().name() + "\n");
        }
        catch (Exception e) {System.err.println();}
    }

    private static void saveMediasToCSV(String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("Name,Year,Score,Genres,Extra,Type\n");
            for (Media media : MediaRepository.getInstance().getAll()) {
                String genresStr = String.join("|", media.getMediaGenres());
                String extra = "";
                if (media instanceof domain.models.medias.Book) extra = ((domain.models.medias.Book) media).getAuthor();
                else if (media instanceof domain.models.medias.Film) extra = ((domain.models.medias.Film) media).getDirector();
                else if (media instanceof domain.models.medias.Album) extra = ((domain.models.medias.Album) media).getArtist();
                bw.write(media.getName() + "," + media.getYear() + "," + media.getScore() + "," + genresStr + "," + extra + "," + media.getMediaType().name() + "\n");
            }
        }
        catch (Exception e) {System.err.println();}
    }

    private static void saveTransactionsToCSV(String filePath) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            bw.write("Id,UserId,MediaId,RentDate,DueDate\n");
            for (Transaction t : TransactionRepository.getInstance().getAll())
                bw.write(t.getId() + "," + t.getUserId() + "," + t.getMediaId() + "," + t.getRentDate().toString() + "," + t.getDueDate().toString() + "\n");
        }
        catch (Exception e) {System.err.println();}
    }
}