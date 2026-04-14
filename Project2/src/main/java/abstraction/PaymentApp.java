package abstraction;



public class PaymentApp implements UPI,Card{
public void pay() {
	System.out.println("payment successfull");
}
public static void main(String[] args) {
    PaymentApp obj = new PaymentApp();
    obj.pay();
}
}
