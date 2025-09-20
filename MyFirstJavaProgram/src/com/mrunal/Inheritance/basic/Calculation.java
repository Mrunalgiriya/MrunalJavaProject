package com.mrunal.Inheritance.basic;

public class Calculation {

		   int z;
			
		   public void addition(int x, int y) {
		      z = x + y;
		      System.out.println("The sum of the given numbers:"+z);
		   }
			
		   public void subtraction(int x, int y) {
		      z = x - y;
		      System.out.println("The difference between the given numbers:"+z);
		   }
		   
		   public void division(int x, int y) {
			   z=x/y;
			   System.out.println("The division between the given numbers:"+z);
		   }
		   public void multiplication(int x, int y) {
				z = x * y;
			      System.out.println("The product of the given numbers:"+z);
			}
			
			public void square(int x) {
				System.out.println("The Square of the "+x+" is: "+x*x);
			}

}
