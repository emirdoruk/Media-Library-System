package domain.interfaces;
import domain.models.medias.Media;
import domain.models.medias.MediaIterator;
import java.util.*;

public interface IMediaRepository  {
    void add(Media media);
    void delete(int id);
    void update(Media media);
    Media findById(int id);
    List<Media> getAll();
    MediaIterator getIterator();
}