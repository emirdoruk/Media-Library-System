package domain.models.medias;
import domain.constants.MediaStatus;
import domain.constants.MediaType;
import java.util.*;


public abstract class Media {
    private int id;
    private String name;
    private int year;
    private double score;
    private int ratingCount;
    private double totalScore;
    private MediaStatus mediaStatus;
    private MediaType mediaType;
    private List<String> mediaGenres;
    private List<Observer> observers = new ArrayList<>();

    public Media(int id, String name, int year, double score, MediaType mediaType, List<String> mediaGenres) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.score = score;
        this.ratingCount = (score > 0) ? 1 : 0;
        this.totalScore = score;
        this.mediaType = mediaType;
        this.mediaGenres = mediaGenres;
        this.mediaStatus = MediaStatus.AVAILABLE;
    }

    public void addScore(double userScore){
        if (userScore < 0.5 || userScore > 5.0) {throw new IllegalArgumentException("");}
        this.totalScore += userScore;
        this.ratingCount++;
        this.score = Math.round((this.totalScore / this.ratingCount) * 10.0) / 10.0;
        notifyObservers(this.name + " score: " + this.score);
    }
    public void addGenres(String newGenre){this.mediaGenres.add(newGenre);}
    public void addObserver(Observer o) {observers.add(o);}
    public void notifyObservers(String msg) {for (Observer o : observers) o.update(msg);}

    public MediaStatus getMediaStatus() {return mediaStatus;}
    public void setMediaStatus(MediaStatus mediaStatus) {this.mediaStatus = mediaStatus; notifyObservers(id + " - " +mediaStatus);}
    public int getYear() {return year;}
    public void setYear(int year) {this.year = year;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public double getScore() {return score;}
    public void setScore(double score) {this.score = Math.round(score * 10.0) / 10.0;}
    public MediaType getMediaType() {return mediaType;}
    public void setMediaType(MediaType mediaType) {this.mediaType = mediaType;}
    public List<String> getMediaGenres() {return mediaGenres;}
    public void setMediaGenres(List<String> mediaGenres) {this.mediaGenres = mediaGenres;}
}
