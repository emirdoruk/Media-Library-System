package infrastructure.iterators;
import domain.models.medias.*;
import java.util.*;

public class MediaListIterator implements MediaIterator{
    private List<Media> mediaList;
    private int position;

    public MediaListIterator(List<Media> mediaList){
        this.mediaList = mediaList;
        this.position = 0;
    }

    public boolean hasNext(){
        return position < mediaList.size();
    }

    public Media next(){
        if (this.hasNext()){return mediaList.get(position++);}
        return null;
    }
}