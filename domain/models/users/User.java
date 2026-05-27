package domain.models.users;
import domain.constants.UserRole;
import domain.models.medias.Observer;

public abstract class User implements Observer{
    private int id;
    private String name;
    private String email;
    private String password;
    private UserRole userRole;
    private int rentalCount;
    private int penaltyCount;

    public User(int id, String name, String email, String password, UserRole userRole) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.userRole = userRole;
        this.rentalCount = 0;
        this.penaltyCount = 0;
    }

    public void increaseRentalCount() {
        this.rentalCount++;
    }

    public void decreaseRentalCount() {
        this.rentalCount--;
    }

    public void addPenaltyCount(int amount) {
        this.penaltyCount+=amount;
    }

    public void update(String message) {}

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public int getRentalCount() {return rentalCount;}
    public void setRentalCount(int rentalCount) {this.rentalCount = rentalCount;}
    public int getPenaltyCount() {return penaltyCount;}
    public void setPenaltyCount(int penaltyCount) {this.penaltyCount = penaltyCount;}
    public UserRole getUserRole() {return userRole;}
    public void setUserRole(UserRole userRole) {this.userRole = userRole;}
}
