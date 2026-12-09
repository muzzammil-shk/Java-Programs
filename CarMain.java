package constructor;

public class CarMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c1 = new Car();
		
		System.out.println();
		
		Car c2 = new Car("BMW", "Black", "M4", 500000);
		c2.showCarDetails();
	}

}
