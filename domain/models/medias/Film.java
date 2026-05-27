package domain.models.medias;
import domain.constants.MediaType;
import java.util.*;

public class Film extends Media{
    private String director;

    public Film(int id, String name, int year, double score, List<String> mediaGenres, String director) {
        super(id, name, year, score, MediaType.FILM, mediaGenres);
        this.director = director;
    }

    public String getDirector() { return director; }
}
