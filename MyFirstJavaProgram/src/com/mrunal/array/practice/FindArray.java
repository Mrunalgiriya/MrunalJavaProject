package com.mrunal.array.practice;
import java.util.Scanner;

public class FindArray {

	public static void main(String[] args) {
		
		int arr[]= {45,74,15,24,65,79,15,97,66,35};
		int searchNum;
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Element to Serch: ");
		searchNum= sc.nextInt();
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i]==searchNum) {
				
				System.out.println("Number Found at "+ i + " Location");
			}
			
		}

	}

}
