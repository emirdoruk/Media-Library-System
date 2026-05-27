package service;
import domain.constants.MediaType;
import domain.constants.MediaStatus;
import domain.interfaces.IMediaRepository;
import domain.models.medias.Media;
import java.util.*;

public class SearchService {
    private final IMediaRepository mediaRepository;

    public SearchService(IMediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    public List<Media> getAllAvailableMedias() {
        List<Media> result = new ArrayList<>();
        for (Media media : mediaRepository.getAll())
            if (media.getMediaStatus() == MediaStatus.AVAILABLE)
                result.add(media);
        return result;
    }

    // NAME CLASSIFICATION
    public List<Media> searchByName(List<Media> sourceList, String keyword) {
        List<Media> result = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) return sourceList;
        String lowerKeyword = keyword.toLowerCase();
        for (Media media : sourceList)
            if (media.getName().toLowerCase().contains(lowerKeyword)) result.add(media);
        return result;
    }

    // TYPE CLASSIFICATION
    public List<Media> filterByType(List<Media> sourceList, MediaType selectedType) {
        List<Media> result = new ArrayList<>();
        for (Media media : sourceList)
            if (media.getMediaType() == selectedType) result.add(media);
        return result;
    }

    // GENRE CLASSIFICATION
    public List<Media> filterByGenre(List<Media> sourceList, String selectedGenre) {
        List<Media> result = new ArrayList<>();
        for (Media media : sourceList)
            for (String genre : media.getMediaGenres())
                if (genre.equalsIgnoreCase(selectedGenre)) {
                    result.add(media);
                    break;
                }
        return result;
    }

    // YEAR CLASSIFICATION
    public List<Media> filterByYear(List<Media> sourceList, int selectedYear) {
        List<Media> result = new ArrayList<>();
        for (Media media : sourceList)
            if (media.getYear() == selectedYear) result.add(media);
        return result;
    }

    public enum SortCriteria {NAME, SCORE, YEAR, ID}

    // ID SORT
    public List<Media> sortByID(List<Media> sourceList) {return mergeSort(sourceList, SortCriteria.ID);}

    // ALPHABETIC SORT
    public List<Media> sortByName(List<Media> sourceList) {return mergeSort(sourceList, SortCriteria.NAME);}

    // SCORE SORT
    public List<Media> sortByScore(List<Media> sourceList) {
        return mergeSort(sourceList, SortCriteria.SCORE);
    }

    // YEAR SORT
    public List<Media> sortByYear(List<Media> sourceList) {
        return mergeSort(sourceList, SortCriteria.YEAR);
    }

    // MERGE SORT
    private List<Media> mergeSort(List<Media> list, SortCriteria criteria) {
        if (list.size() <= 1) return list;
        int mid = list.size() / 2;
        List<Media> left = new ArrayList<>(list.subList(0, mid));
        List<Media> right = new ArrayList<>(list.subList(mid, list.size()));
        left = mergeSort(left, criteria);
        right = mergeSort(right, criteria);
        return merge(left, right, criteria);
    }

    private List<Media> merge(List<Media> left, List<Media> right, SortCriteria criteria) {
        List<Media> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < left.size() && j < right.size()) {
            if (compareMedias(left.get(i), right.get(j), criteria) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        return result;
    }

    private int compareMedias(Media m1, Media m2, SortCriteria criteria) {
        if (criteria == SortCriteria.NAME) {
            return m1.getName().compareToIgnoreCase(m2.getName());
        }
        else if (criteria == SortCriteria.SCORE) {
            if (m1.getScore() > m2.getScore()) return 1;
            if (m1.getScore() < m2.getScore()) return -1;
            return 0;
        }
        else if (criteria == SortCriteria.YEAR) {
            if (m1.getYear() > m2.getYear()) return 1;
            if (m1.getYear() < m2.getYear()) return -1;
            return 0;
        }
        else if (criteria == SortCriteria.ID) {
            if (m1.getId() > m2.getId()) return 1;
            if (m1.getId() < m2.getId()) return -1;
            return 0;
        }
        return 0;
    }
}