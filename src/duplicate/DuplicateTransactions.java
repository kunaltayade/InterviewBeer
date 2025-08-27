package duplicate;

import java.util.*;

public class DuplicateTransactions {

    public static List<Transaction> findDuplicates(List<Transaction> transactions) {
        Set<Transaction> uniqueTransactions = new HashSet<>();
        Set<Transaction> duplicateTransactions = new HashSet<>();

        for (Transaction txn : transactions) {
            if (!uniqueTransactions.add(txn)) {
                duplicateTransactions.add(txn); // already exists
            }
        }

        return new ArrayList<>(duplicateTransactions);
    }

    public static void main(String[] args) {
        List<Transaction> txns = List.of(
                new Transaction("T1", 100.0, "Book"),
                new Transaction("T2", 200.0, "Food"),
                new Transaction("T1", 100.0, "Book"),   // duplicate
                new Transaction("T3", 300.0, "Movie"),
                new Transaction("T2", 200.0, "Food")    // duplicate
        );

        List<Transaction> duplicates = findDuplicates(txns);

        System.out.println("Duplicate Transactions:");
        for (Transaction txn : duplicates) {
            System.out.println(txn.id + ", " + txn.amount + ", " + txn.description);
        }
    }
}
