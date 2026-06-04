package practice;

public class MainApp {

	public static void main(String[] args) {
		Payment p;
		
		System.out.println("Credit Card Payment");
		p = new CreditCard("1234567891234567", 233, 12000.0);
		p.validateDetails();
		p.processPayment(10000.0);
		p.generateReceipt();
		
		System.out.println();
		
		System.out.println("UPI Payment");
		p = new UPIPayment("saifalik218@okicici", 1234);
		p.validateDetails();
		p.processPayment(200.0);
		p.generateReceipt();
		
		System.out.println();
		
		System.out.println("Net banking");
		p = new NetBanking("admin", "1234", 4321);
		p.validateDetails();
		p.processPayment(12000.0);
		p.generateReceipt();

	}

}
