package constructor;

public class BookMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book bk = new Book();
		
		System.out.println();
		
		Book bk1 = new Book("The Guid", "R.K Narayan", 2, 500);
		bk1.showBookData();
	}

}
