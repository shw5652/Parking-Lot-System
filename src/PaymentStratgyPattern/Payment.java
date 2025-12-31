package PaymentStratgyPattern;

public class Payment {

    private double amount;
    private PaymentStrategy paymentStrategy;

    public Payment(double ammount, PaymentStrategy paymentStrategy){
        this.amount = amount;
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment(){
        if(amount>0){
            paymentStrategy.processPayment(amount);
        } else{
            System.out.println("Invalid payment amount.");
        }
    }

}
