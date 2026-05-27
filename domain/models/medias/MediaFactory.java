package domain.models.medias;
import domain.constants.MediaType;
import java.util.*;

public class MediaFactory {
    private static int[] mediaCounters = {1000,2000,3000,4000};
    public static Media createMedia(String name, int year, double score, List<String> mediaGenres, String extra, MediaType type){
        int id = 0;
        switch (type){
            case BOOK:
                id = mediaCounters[0]++;
                return new Book(id, name, year, score, mediaGenres, extra);
            case FILM:
                id =  mediaCounters[1]++;
                return new Film(id, name, year, score, mediaGenres, extra);
            case ALBUM:
                id =  mediaCounters[2]++;
                return new Album(id, name, year, score, mediaGenres, extra);
            case GAME:
                id =   mediaCounters[3]++;
                return new Game(id, name, year, score, mediaGenres);
            default: return null;
        }
    }
}