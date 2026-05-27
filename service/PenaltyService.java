package service;
import domain.constants.MediaType;
import domain.models.penalties.DamagePenaltyInterface;
import domain.models.penalties.OverduePenaltyInterface;

public class PenaltyService {
    private OverduePenaltyInterface overdueStrategy;
    private DamagePenaltyInterface damageStrategy;

    public PenaltyService(OverduePenaltyInterface overdueStrategy, DamagePenaltyInterface damageStrategy) {
        this.overdueStrategy = overdueStrategy;
        this.damageStrategy = damageStrategy;
    }

    public void setOverdueStrategy(OverduePenaltyInterface overdueStrategy) {this.overdueStrategy = overdueStrategy;}
    public void setDamageStrategy(DamagePenaltyInterface damageStrategy) {this.damageStrategy = damageStrategy;}

    public double calculateOverduePenalty(MediaType type, int daysOverdue) {
        if (overdueStrategy == null) {throw new IllegalStateException("");}
        return overdueStrategy.calculate(type, daysOverdue);
    }

    public double calculateDamagePenalty(MediaType type) {
        if (damageStrategy == null) {throw new IllegalStateException("");}
        return damageStrategy.calculate(type);
    }
}