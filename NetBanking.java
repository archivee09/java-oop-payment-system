public class NetBanking implements PaymentMethod{
    @Override
    public void processPayment(double amount){
        System.out.println("Paid Rs."+ amount+" using Net Banking");
    }
}