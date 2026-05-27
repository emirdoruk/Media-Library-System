package domain.models;
import java.time.LocalDate;
import domain.constants.MediaType;

public class Transaction {
    private int id;
    private int userId;
    private int mediaId;
    private LocalDate rentDate;
    private LocalDate dueDate;

    public Transaction(int id, int userId, int mediaId) {
        this.id = id;
        this.userId = userId;
        this.mediaId = mediaId;
        this.rentDate = LocalDate.now();
        this.dueDate = rentDate.plusDays(14);
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public int getUserId() {return userId;}
    public void setUserId(int userId) {this.userId = userId;}
    public int getMediaId() {return mediaId;}
    public void setMediaId(int mediaId) {this.mediaId = mediaId;}
    public LocalDate getRentDate() {return rentDate;}
    public void setRentDate(LocalDate rentDate) {this.rentDate = rentDate;}
    public LocalDate getDueDate() {return dueDate;}
    public void setDueDate(LocalDate dueDate) {this.dueDate = dueDate;}
}
