public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        CreditCard creditCard = new CreditCard();
        PayPal paypal = new PayPal();

        // Bitcoin with transaction ID
        Bitcoin bitcoin = new Bitcoin("BTC-TXN-12345");

        System.out.println("Attempting payment with Credit Card:");
        processor.processPayment(creditCard);

        System.out.println("\nAttempting payment with PayPal:");
        processor.processPayment(paypal);

        System.out.println("\nAttempting payment with Bitcoin:");
        processor.processPayment(bitcoin);
    }
}
