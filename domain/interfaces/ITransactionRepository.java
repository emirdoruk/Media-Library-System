package domain.interfaces;
import domain.models.Transaction;
import java.util.*;

public interface ITransactionRepository {
    void add(Transaction transaction);
    void update(Transaction transaction);
    Transaction findById(int id);
    List<Transaction> findByUserId(int userId);
    List<Transaction> getAll();
}