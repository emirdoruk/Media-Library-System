package domain.models.penalties;
import domain.constants.MediaType;

public class OverduePenalty implements OverduePenaltyInterface {
    public double calculate(MediaType type, int daysOverdue) {
        if (daysOverdue <= 0) return 0.0;
        switch (type) {
            case BOOK: return daysOverdue * 1.5;
            case FILM: return daysOverdue * 3.0;
            case ALBUM: return daysOverdue * 7.0;
            case GAME: return daysOverdue * 5.0;
            default: return daysOverdue * 1.0;
        }
    }
}