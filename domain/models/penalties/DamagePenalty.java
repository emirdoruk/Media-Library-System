package domain.models.penalties;
import domain.constants.MediaType;

public class DamagePenalty implements DamagePenaltyInterface {
    public double calculate(MediaType type) {
        switch (type) {
            case BOOK: return 50.0;
            case FILM: return 100.0;
            case ALBUM: return 400.0;
            case GAME: return 250.0;
            default: return 1.0;
        }
    }
}