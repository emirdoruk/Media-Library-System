package domain.models.penalties;
import domain.constants.MediaType;

public interface OverduePenaltyInterface {
    double calculate(MediaType type, int daysOverdue);
}