package constructor;

import java.util.Scanner;

public class Car {
	private String name;
	private String color;
	private String model;
	private double price;
	
	public Car() {
		acceptCarDetails();
		showCarDetails();
	}
	
	public Car(String name, String color, String model, double price){
		setName(name);
		setColor(color);
		setModel(model);
		setPrice(price);
	}
	
	
	public void setName(String n) {
		name = n;
	}
	
	public String getName() {
		return name;
	}
	
	public void setColor(String c) {
		color = c;
	}
	
	public String getColor() {
		return color;
	}
	
	public void setModel(String m) {
		model = m;
	}
	
	public String getModel() {
		return model;
	}
	
	public void setPrice(double p) {
		price = p;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void acceptCarDetails() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Car Brand Name:- ");
		setName(sc.next());
		
		System.out.println("Enter Car Color:- ");
		setColor(sc.next());
		
		System.out.println("Enter Car Model:- ");
		setModel(sc.next());
		
		System.out.println("Enter Car Price:- ");
		setPrice(sc.nextDouble());
	}
	
	public void showCarDetails() {
		System.out.println("Car Brand Name:- "+getName());
		System.out.println("Car Color:- "+getColor());
		System.out.println("Car Model:- "+getModel());
		System.out.println("Car Price:- "+getPrice());
	}
}
