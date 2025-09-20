package com.mrunal.Inheritance.basic;

import java.util.Scanner;

public class Calculator extends Calculation{
	
	

	public static void main(String[] args) {
		int a, b, calc;
		Scanner sc=new Scanner(System.in);
	      Calculator demo = new Calculator();
	      
	      System.out.println("Enter 2 Numbers: ");
	      a=sc.nextInt();
	      b=sc.nextInt();
	      System.out.println("a="+a + "  b="+b);
	      
	      System.out.println("\n1.Addition \n2.Subtraction \n3.Multiplication \n4.DivisionSelect \n5.Square \nSelect Any Option: ");
	      calc =sc.nextInt();	   
	    switch  (calc) {
	    case 1:
	      demo.addition(a, b);
	      break;
	    case 2:
	      demo.subtraction(a, b);
	      break;
	    case 3:
	      demo.multiplication(a, b);
	      break;
	    case 4:
	      demo.division(a, b);
	      break;
	    case 5:
	      demo.square(a);
	      demo.square(b);
	      break;
	    default:
	    	System.out.println("Enter Wrong selection");
	    }
	    
	      

	}

}
