package Laboratory_4;
// Новий спосіб оплати
public class BitcoinPayment implements Payable {
    @Override
    public void pay(double amount) {
        System.out.println("Оплата біткоїнами на суму: " + amount + " BTC-еквівалент");
    }
}
