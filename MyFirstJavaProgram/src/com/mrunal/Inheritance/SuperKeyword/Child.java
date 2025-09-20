package com.mrunal.Inheritance.SuperKeyword;

public class Child extends ParentClass{
	
	int num=10;
	
	public void display() {
		System.out.println("This is the display method of subclass");
	}
	
	public void myMethod() {
		Child ch= new Child();
		super.display();
		ch.display();
		
			
		System.out.println("value of the variable named num in sub class:"+ ch.num);	    
	    System.out.println("value of the variable named num in super class:" + super.num);
	}
		
	public static void main(String[] args) {
		Child obj= new Child();
		obj.myMethod();
	}

}
