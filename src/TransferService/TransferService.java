package TransferService;

public class TransferService {

    public static boolean transfer(Account from, Account to, int amount) {
        Account first = from.getId() < to.getId() ? from : to;
        Account second = from.getId() < to.getId() ? to : from;

        // Lock accounts in consistent order to avoid deadlock
        first.getLock().lock();
        second.getLock().lock();
        try {
            if (from.getBalance() < amount) {
                System.out.println("❌ Insufficient funds in account " + from.getId());
                return false;
            }

            from.debit(amount);
            to.credit(amount);

            System.out.println("✅ Transferred " + amount + " from " + from.getId() + " to " + to.getId());
            return true;
        } finally {
            second.getLock().unlock();
            first.getLock().unlock();
        }
    }
}
