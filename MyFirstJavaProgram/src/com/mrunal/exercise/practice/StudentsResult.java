package com.mrunal.exercise.practice;
import java.util.Scanner;


public class StudentsResult {
	
	public static void main(String[] args) {
		
		int studRollNo;
		String studName;
		double  studPercent;
		Scanner sc=new Scanner(System.in);
		for (int i=1; i<=2; i++) {			
			System.out.println("Enter Roll No: ");
			studRollNo = sc.nextInt();
			
			System.out.println("Enter Student Name: ");
			studName = sc.next();
			
			System.out.println("Enter Student Percentage: ");
			studPercent = sc.nextDouble();
			
			System.out.println("Student Details: \nStudent rollno: "+studRollNo+"\nStudent name: "+studName+"\nStudent Percent: "+studPercent);
		} 
}
}
