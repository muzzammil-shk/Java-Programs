package constructor;

public class Book1 {
	String title;
	String author;
	double price;
	
	Book1(){
		title = "Java";
		author = "James Gosling";
		price = 500;
	}
	
	Book1(String t, String a){
		title = t;
		author = a;
	}
	
	Book1(String t, String a, double p){
		title = t;
		author = a;
		price = p;
	}
	
	void display() {
		System.out.println("Title:- "+title);
		
		System.out.println("Author:- "+author);
		
		System.out.println("Price:- "+price);
		
		System.out.println();
	}
}
