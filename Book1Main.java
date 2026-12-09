package constructor;

public class Book1Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book1 b1 = new Book1();
		
		Book1 b2 = new Book1("C", "Dennis Ritchie");
		
		Book1 b3 = new Book1("Python", "Guido", 400);
		
		b1.display();
		b2.display();
		b3.display();
	}

}
