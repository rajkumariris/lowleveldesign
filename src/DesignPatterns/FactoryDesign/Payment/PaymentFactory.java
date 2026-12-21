package DesignPatterns.FactoryDesign.Payment;

public class PaymentFactory {



    public  static Payment getPayment(String type){
        if(type.equals("Paytm")){
            return new Paytm();

        }
        else if(type.equals("GooglePay")){
            return new GooglePay();
        }
        else if(type.equals("Phonepe")){
            return new Phonepe();

        }
        throw new IllegalArgumentException("Invalid payment type: " + type);
    }
}
