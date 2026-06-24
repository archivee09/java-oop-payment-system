public class PaymentService{
    public void makePayment(PaymentMethod chosenPaymentmethod, double amount){
        chosenPaymentmethod.processPayment(amount);
    }
}