public class UPI implements PaymentMethod{
    @Override
    public void processPayment(double amount){
        System.out.println("Paid Rs."+ amount + " using UPI");
    }
}