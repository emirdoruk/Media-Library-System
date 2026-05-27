package service;

import domain.constants.MediaStatus;
import domain.models.Transaction;
import domain.models.medias.Media;
import domain.models.users.User;
import infrastructure.repositories.MediaRepository;
import infrastructure.repositories.TransactionRepository;
import infrastructure.repositories.UserRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private final MediaRepository mediaRepository;
    private final TransactionRepository transactionRepository;
    private final AuthenticationService authService;
    private final PenaltyService penaltyService;

    public RentalService(MediaRepository mediaRepository, TransactionRepository transactionRepository, AuthenticationService authService, PenaltyService penaltyService) {
        this.mediaRepository = mediaRepository;
        this.transactionRepository = transactionRepository;
        this.authService = authService;
        this.penaltyService = penaltyService;
    }

    public void rentMedia(int mediaId) {
        if (!authService.isLoggedIn()) {throw new IllegalStateException("PLEASE LOGIN TO RENT MEDIA");}
        User currentUser = authService.getCurrentUser();
        Media media = mediaRepository.findById(mediaId);
        if (media == null) {throw new IllegalArgumentException("Media not found in the system.");}
        if (media.getMediaStatus() != MediaStatus.AVAILABLE) {throw new IllegalStateException("This media is currently not available for rent. (Status: " + media.getMediaStatus() + ")");}
        int newTransactionId = transactionRepository.getAll().size() + 1;
        Transaction newTransaction = new Transaction(newTransactionId, currentUser.getId(), mediaId);
        newTransaction.setRentDate(LocalDate.now());
        newTransaction.setDueDate(LocalDate.now().plusDays(14));
        transactionRepository.add(newTransaction);
        media.setMediaStatus(MediaStatus.RENTED);
        mediaRepository.update(media);
        currentUser.increaseRentalCount();
        UserRepository.getInstance().update(currentUser);
    }

    public List<String> getActiveRentalsForCurrentUser() {
        if (!authService.isLoggedIn()) {throw new IllegalStateException("PLEASE LOGIN TO SEE YOUR RENTALS");}
        User currentUser = authService.getCurrentUser();
        List<String> activeRentals = new ArrayList<>();
        for (Transaction transaction : transactionRepository.findByUserId(currentUser.getId())) {
            Media media = mediaRepository.findById(transaction.getMediaId());
            if (media != null && (media.getMediaStatus() == MediaStatus.RENTED || media.getMediaStatus() == MediaStatus.PENDING)) {
                String rentalInfo = String.format("Media ID: %d | %s (%s) -> Due Date: %s [Status: %s]", media.getId(), media.getName(), media.getMediaType(), transaction.getDueDate(), media.getMediaStatus());
                activeRentals.add(rentalInfo);
            }
        }
        return activeRentals;
    }

    public void requestReturn(int mediaId) {
        if (!authService.isLoggedIn()) {throw new IllegalStateException("PLEASE LOGIN TO REQUEST A RETURN");}
        User currentUser = authService.getCurrentUser();
        Media media = mediaRepository.findById(mediaId);
        if (media == null) {throw new IllegalArgumentException("Media not found.");}
        if (media.getMediaStatus() != MediaStatus.RENTED) {throw new IllegalArgumentException("This media is not currently rented. You cannot return it.");}
        boolean isUsersRental = false;
        for (Transaction t : transactionRepository.findByUserId(currentUser.getId()))
            if (t.getMediaId() == mediaId) {
                isUsersRental = true;
                break;
            }
        if (!isUsersRental) {throw new IllegalArgumentException("You can only request a return for your own rentals.");}
        media.setMediaStatus(MediaStatus.PENDING);
        mediaRepository.update(media);
    }

    public double approveReturn(int mediaId, boolean isDamaged) {
        Media media = mediaRepository.findById(mediaId);
        if (media == null) {throw new IllegalArgumentException("Media not found.");}
        if (media.getMediaStatus() != MediaStatus.PENDING) {throw new IllegalArgumentException("This media is not pending for return.");}
        Transaction activeTransaction = null;
        for (Transaction t : transactionRepository.getAll())
            if (t.getMediaId() == mediaId) activeTransaction = t;
        if (activeTransaction == null) {throw new IllegalStateException("Transaction record not found.");}
        User user = UserRepository.getInstance().findById(activeTransaction.getUserId());

        double penalty = 0.0;
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(activeTransaction.getDueDate(), LocalDate.now());
        int daysOverdue = (int) Math.max(0, daysBetween);
        if (daysOverdue > 0) {penalty += penaltyService.calculateOverduePenalty(media.getMediaType(), daysOverdue);}
        if (isDamaged) {penalty += penaltyService.calculateDamagePenalty(media.getMediaType());}
        media.setMediaStatus(isDamaged ? MediaStatus.DAMAGED : MediaStatus.AVAILABLE);
        mediaRepository.update(media);
        if (user != null) {
            user.decreaseRentalCount();
            UserRepository.getInstance().update(user);
        }
        return penalty;
    }
}