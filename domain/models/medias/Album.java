package domain.models.medias;
import domain.constants.MediaType;
import java.util.*;

public class Album extends Media {
    private String artist;

    public Album(int id, String name, int year, double score, List<String> mediaGenres, String artist) {
        super(id, name, year, score, MediaType.ALBUM, mediaGenres);
        this.artist = artist;
    }

    public String getArtist() { return artist; }
}