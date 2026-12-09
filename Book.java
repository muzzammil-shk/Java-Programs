package constructor;

import java.util.Scanner;

public class Book {
	private String name;
	private String authorName;
	private int quantity;
	private double price;
	
	public Book() {
		acceptBookData();
		showBookData();
	}
	
	public Book(String name, String authorName, int quantity, double price) {
		setName(name);
		setAuthorName(authorName);
		setQuantity(quantity);
		setPrice(price);
	}
	
	public void setName(String n) {
		name = n;
	}
	
	public String getName() {
		return name;
	}
	
	public void setAuthorName(String an) {
		authorName = an;
	}
	
	public String getAuthorName() {
		return authorName;
	}
	
	public void setQuantity(int q) {
		quantity = q;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setPrice(double p) {
		price = p;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void acceptBookData() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Book Name:-");
		setName(sc.next());
		
		System.out.println("Enter Book Author Name:-");
		setAuthorName(sc.next());
		
		System.out.println("Enter Book Quantity:-");
		setQuantity(sc.nextInt());
		
		System.out.println("Enter Book Price:-");
		setPrice(sc.nextDouble());
	}
	
	public void showBookData() {
		System.out.println("Book Name:-"+getName());
		System.out.println("Book Author Name:-"+getAuthorName());
		System.out.println("Book Quantity:-"+getQuantity());
		System.out.println("Price of 1 Book:-"+getPrice());
	}
}
