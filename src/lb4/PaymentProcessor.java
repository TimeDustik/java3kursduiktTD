package Laboratory_4;
// Відредагований варіант
public class PaymentProcessor {
    private Payable paymentMethod;

    public PaymentProcessor(Payable paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(double amount) {
        paymentMethod.pay(amount);
    }
}