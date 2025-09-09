package com.mrunal.classesandobject.template;
import java.util.Scanner;

public class Pizza {
	
	String name;
	int price;
	
	void display() {
		
		System.out.println("Pizza Name :" +name);
		System.out.println("Pizza Price :" +price);
	}
	
	
	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		
		Pizza pizza1 = new Pizza();
		pizza1.name = "Onion Pizza";
		pizza1.price =129;
		
		Pizza pizza2 = new Pizza();
		pizza2.name = "Paneer Tikka Pizza";
		pizza2.price =179;
		
		System.out.println("Welcome to Pizza Shop \nSelect Your Pizza Choice: 1 or 2\n:");
		
		int choice = sc.nextInt();
		
		pizza1.display();
		pizza2.display();
				
		
	}

}
