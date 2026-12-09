package constructor;

public class CountOfObjects {
	
	static int count = 0;
	
	CountOfObjects(){
		count++;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CountOfObjects obj1 = new CountOfObjects();
		
		CountOfObjects obj2 = new CountOfObjects();
		
		System.out.println("Number of object created of class are:- "+count);
	}

}
