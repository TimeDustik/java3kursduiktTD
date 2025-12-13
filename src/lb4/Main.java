package Laboratory_4;

public class Main {
    public static void main(String[] args) {
        // Оплата кредиткою
        PaymentProcessor ccProcessor = new PaymentProcessor(new CreditCardPayment());
        ccProcessor.processPayment(1500);

        // Оплата через PayPal
        PaymentProcessor ppProcessor = new PaymentProcessor(new PayPalPayment());
        ppProcessor.processPayment(2500);

        // Оплата біткоїнами
        PaymentProcessor btcProcessor = new PaymentProcessor(new BitcoinPayment());
        btcProcessor.processPayment(0.05);
    }
}