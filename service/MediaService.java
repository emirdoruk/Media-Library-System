package service;
import domain.constants.MediaStatus;
import domain.constants.MediaType;
import domain.constants.UserRole;
import domain.interfaces.IMediaRepository;
import domain.models.medias.Media;
import domain.models.medias.MediaFactory;
import domain.models.users.User;
import java.util.*;

public class MediaService {
    private final IMediaRepository mediaRepository;
    private final AuthenticationService authService;

    public MediaService(IMediaRepository mediaRepository, AuthenticationService authService) {
        this.mediaRepository = mediaRepository;
        this.authService = authService;
    }

    private void checkUserRole(UserRole... allowedRoles) {
        if (!authService.isLoggedIn()) {throw new IllegalStateException("PLEASE LOGIN");}

        User currentUser = authService.getCurrentUser();
        for (UserRole role : allowedRoles)
            if (currentUser.getUserRole() == role) return;

        throw new SecurityException("CANNOT DO IT");
    }

    public void addMedia(String name, int year, double score, List<String> genres, String extra, MediaType type) {
        checkUserRole(UserRole.LIBRARIAN, UserRole.ADMIN);
        Media newMedia = MediaFactory.createMedia(name, year, score, genres, extra, type);

        if (newMedia != null) {
            mediaRepository.add(newMedia);
            System.out.println(name + "ADDED");
        }
        else {throw new IllegalArgumentException("ERROR");}
    }

    public void removeMedia(int mediaId) {
        checkUserRole(UserRole.LIBRARIAN, UserRole.ADMIN);
        Media media = mediaRepository.findById(mediaId);
        if (media == null) {throw new IllegalArgumentException("NO MEDIA WITH THIS ID");}
        if (media.getMediaStatus() == MediaStatus.RENTED) {throw new IllegalStateException("RENTED ITEMS CANNOT BE DELETED");}

        mediaRepository.delete(mediaId);
        System.out.println("DELETED");
    }

    public void updateMediaStatus(int mediaId, MediaStatus newStatus) {
        checkUserRole(UserRole.LIBRARIAN, UserRole.ADMIN);
        Media media = mediaRepository.findById(mediaId);
        if (media == null) {throw new IllegalArgumentException("NO MEDIA WITH THIS ID");}

        media.setMediaStatus(newStatus);
        mediaRepository.update(media);
    }

    public void rateMedia(int mediaId, double score) {
        if (!authService.isLoggedIn()) {throw new IllegalStateException("PLEASE LOGIN");}

        Media media = mediaRepository.findById(mediaId);
        if (media == null) {throw new IllegalArgumentException("NO MEDIA");}

        media.addScore(score);
        mediaRepository.update(media);
    }
}