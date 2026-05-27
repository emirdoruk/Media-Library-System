package infrastructure.repositories;
import domain.interfaces.ITransactionRepository;
import domain.models.Transaction;
import java.util.*;

public class TransactionRepository implements ITransactionRepository {
    private static TransactionRepository instance;
    private List<Transaction> transactionList;

    private TransactionRepository() {
        this.transactionList = new ArrayList<>();
    }

    public static TransactionRepository getInstance() {
        if (instance == null) {
            instance = new TransactionRepository();
        }
        return instance;
    }

    public void add(Transaction transaction) {
        transactionList.add(transaction);
    }

    public Transaction findById(int id) {
        for (Transaction t : transactionList) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    public List<Transaction> findByUserId(int userId) {
        // Senin vizyonunu gerçeğe dönüştürecek o kritik metot!
        List<Transaction> userTransactions = new ArrayList<>();
        for (Transaction t : transactionList) {
            if (t.getUserId() == userId) {
                userTransactions.add(t);
            }
        }
        return userTransactions;
    }

    public List<Transaction> getAll() {
        return transactionList;
    }

    public void update(Transaction updatedTransaction) {
        for (int i = 0; i < transactionList.size(); i++) {
            if (transactionList.get(i).getId() == updatedTransaction.getId()) {
                transactionList.set(i, updatedTransaction);
                return;
            }
        }
    }
}