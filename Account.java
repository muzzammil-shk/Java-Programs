package constructor;

public class Account {
	String accountNumber;
	double balance;
	
	Account(){
		accountNumber = "322536718";
		balance = 5000;
	}
	
	Account(String a, double b){
		if(a != null && a.length() > 0) {
			accountNumber = a;
		}
		else {
			System.out.println("Invalid Account Number!");
		}
		
		if(b >= 0) {
			balance = b;
		}
		else {
			System.out.println("Invalid Balance!");
		}
	}
	
	public void display() {
		System.out.println("Account Number:- "+accountNumber);
		
		System.out.println("Balance:- "+balance);
		
		System.out.println();
	}
}
