import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Super-simple in-memory demo (single-threaded for clarity). */
public class IdempotentPayments {

    // fake "database" of payments: paymentId -> amountInCents
    private final Map<String, Long> payments = new HashMap<>();

    // idempotency store: idempotencyKey -> paymentId already created
    private final Map<String, String> idempotency = new HashMap<>();

    /**
     * Creates a payment once per idempotencyKey.
     * If the same key is used again, returns the original paymentId.
     */
    public String createPayment(String idempotencyKey, long amountInCents) {
        // If we’ve seen this key before, return the same result
        String existingPaymentId = idempotency.get(idempotencyKey);
        if (existingPaymentId != null) {
            return existingPaymentId;
        }

        // First time for this key → create a new payment
        String newPaymentId = UUID.randomUUID().toString();
        payments.put(newPaymentId, amountInCents);

        // Remember that this key now maps to that payment
        idempotency.put(idempotencyKey, newPaymentId);

        return newPaymentId;
    }

    // Demo
    public static void main(String[] args) {
        IdempotentPayments svc = new IdempotentPayments();

        String key = "req-123"; // client-provided idempotency key
        String p1 = svc.createPayment(key, 10_00L); // $10.00
        String p2 = svc.createPayment(key, 10_00L); // same key → same paymentId

        System.out.println(p1); // e.g., 3c2e... (some UUID)
        System.out.println(p2); // same as p1
        System.out.println("Same id? " + p1.equals(p2)); // true
    }
}
