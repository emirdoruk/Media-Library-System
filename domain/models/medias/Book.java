package domain.models.medias;
import domain.constants.MediaType;
import java.util.*;

public class Book extends Media {
    private String author;

    public Book(int id, String name, int year, double score, List<String> mediaGenres, String author) {
        super(id, name, year, score, MediaType.BOOK, mediaGenres);
        this.author = author;
    }

    public String getAuthor() { return author; }
}
