package duplicate;

import java.util.Objects;

class Transaction {
    String id;
    double amount;
    String description;

    public Transaction(String id, double amount, String description) {
        this.id = id;
        this.amount = amount;
        this.description = description;
    }

    // Optional: equals and hashCode if comparing full transaction
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transaction)) return false;
        Transaction that = (Transaction) o;
        return Double.compare(that.amount, amount) == 0 &&
                Objects.equals(id, that.id) &&
                Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, description);
    }
}
