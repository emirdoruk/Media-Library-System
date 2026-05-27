package domain.models.penalties;
import domain.constants.MediaType;

public interface DamagePenaltyInterface {
    double calculate(MediaType type);
}