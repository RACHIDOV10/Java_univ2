package tp7;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor(5);

        // Ajouter des méthodes de paiement
        processor.addMethod(new CreditCard("1234 5678 9876 5432", "Alice Dupont", 500.0));
        processor.addMethod(new PayPal("bob@example.com", 200.0));
        processor.addMethod(new Bitcoin("1A2b3C4d5E", 0.10));

        // Lancer un traitement
        processor.processPayments(100.0);
    }
}