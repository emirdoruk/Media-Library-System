package infrastructure.repositories;
import domain.interfaces.IMediaRepository;
import domain.models.medias.Media;
import domain.models.medias.MediaIterator;
import infrastructure.iterators.MediaListIterator;
import java.util.*;

public class MediaRepository implements IMediaRepository{
    private static MediaRepository instance;
    private List<Media> mediaList;

    private MediaRepository() {
        this.mediaList = new ArrayList<>();
    }

    public static MediaRepository getInstance() {
        if (instance == null) {instance = new MediaRepository();}
        return instance;
    }

    public void add(Media media) {
        mediaList.add(media);
    }

    public void delete(int id) {
        mediaList.removeIf(media -> media.getId() == id);
    }

    public void update(Media updatedMedia) {
        for (int i = 0; i < mediaList.size(); i++) {
            if (mediaList.get(i).getId() == updatedMedia.getId()) {
                mediaList.set(i, updatedMedia);
                return;
            }
        }
    }

    public Media findById(int id) {
        for (Media media : mediaList)
            if (media.getId() == id) return media;
        return null;
    }

    public List<Media> getAll() {
        return mediaList;
    }

    public MediaIterator getIterator() {
        return new MediaListIterator(this.mediaList);
    }
}
