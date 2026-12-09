package constructor;

public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account a1 = new Account();
		a1.display();
		
		Account a2 = new Account("12345", 100000);
		a2.display();
		
		Account a3 = new Account("", -500);
		
//		a1.display();
//		a2.display();
		a3.display();
	}

}
