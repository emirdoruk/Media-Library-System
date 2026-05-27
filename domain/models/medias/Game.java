package domain.models.medias;
import domain.constants.MediaType;
import java.util.*;

public class Game extends Media{
    public Game(int id, String name, int year, double score, List<String> mediaGenres) {
        super(id, name, year, score, MediaType.GAME, mediaGenres);
    }
}