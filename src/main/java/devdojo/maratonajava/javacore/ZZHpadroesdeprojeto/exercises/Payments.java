package main.java.devdojo.maratonajava.javacore.ZZHpadroesdeprojeto.exercises;

public interface Payments {
    String pay(double amount);
}

    class CreditCardPayment implements Payments {
        @Override
        public String pay(double amount) {
            return "Paying " + amount + " with Credit Card";
        }
    }

    class PixPayment implements Payments {
        @Override
        public String pay(double amount) {
            return "Paying " + amount + " with Pix";
        }
    }

    class PaypalPayment implements Payments {
        @Override
        public String pay(double amount) {
            return "Paying " + amount + " with Paypal";
        }
}

class PaymentFactory{
    public static Payments newPayments(PaymentType paymentType){
        switch (paymentType){
            case CREDIT: return new CreditCardPayment();
            case PIX: return new PixPayment();
            case PAYPAL: return new PaypalPayment();
            default: throw new IllegalArgumentException("No payment method found for this option!");
        }
    }
}

enum PaymentType{
    CREDIT,
    PIX,
    PAYPAL
}

class Global {
    public static void main(String[] args) {
        Payments credit = PaymentFactory.newPayments(PaymentType.CREDIT);
        Payments pix = PaymentFactory.newPayments(PaymentType.PIX);
        Payments paypal = PaymentFactory.newPayments(PaymentType.PAYPAL);

        System.out.println(credit.pay(1000));
        System.out.println(pix.pay(1000));
        System.out.println(paypal.pay(1000));
    }
}
