public class Main{
    public static void main(String[]args){
        PaymentService ps=new PaymentService();
        UPI upi=new UPI();
        NetBanking nb=new NetBanking();
        CreditCard cc=new CreditCard();
        ps.makePayment(upi,500);
        ps.makePayment(nb,1000);
        ps.makePayment(cc,2000);
    }
}