package DesignPatterns.FactoryDesign.Payment;

public class PaymentService {

    public static void main(String[] args) {
       Payment payment=  PaymentFactory.getPayment("GooglePay");
       payment.pay();
    }
}
