interface Payment {
    void pay();
}

class CreditCardPayment implements Payment {
    public void pay() {
        System.out.println("Pay with Credit Card");
    }
}

class UPIPayment implements Payment {
    public void pay() {
        System.out.println("Pay with UPI");
    }
}
public class m4_q2 {
    public static void main(String[] args) {
        CreditCardPayment cred = new CreditCardPayment();
        cred.pay();

        UPIPayment upi = new UPIPayment();
        upi.pay();
    }
}
