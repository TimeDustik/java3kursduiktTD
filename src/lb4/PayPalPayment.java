package Laboratory_4;

public class PayPalPayment implements Payable {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата через PayPal на суму: " + amount + " грн");
    }
}
