package tp7;

public class PaymentProcessor {
    private PaymentMethod[] methods;
    private int count;

    public PaymentProcessor(int capacity) {
        methods = new PaymentMethod[capacity];
        count = 0;
    }

    public void addMethod(PaymentMethod m) {
        if (count < methods.length) {
            methods[count++] = m;
        } else {
            System.out.println("Capacité max atteinte !");
        }
    }

    public void processPayments(double amount) {
        System.out.printf("=== Traitement des paiements de %.2f ===%n", amount);
        for (int i = 0; i < count; i++) {
            PaymentMethod m = methods[i];
            System.out.println("-> Via " + m.getName());
            if (m.pay(amount)) {
                m.refund(amount / 2); // petit test de remboursement
            }
            System.out.println();
        }
    }
}