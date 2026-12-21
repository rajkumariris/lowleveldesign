package DesignPatterns.FactoryDesign.Payment;

public class GooglePay implements Payment {
    @Override
    public int pay() {
        System.out.print("Google pay payment");
        return 0;
    }
}
