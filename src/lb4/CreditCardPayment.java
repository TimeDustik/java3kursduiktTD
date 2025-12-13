package Laboratory_4;

public class CreditCardPayment implements Payable {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата кредитною карткою на суму: " + amount + " грн");
    }
}
