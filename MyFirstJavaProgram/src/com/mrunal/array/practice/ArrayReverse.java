package com.mrunal.array.practice;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayReverse {

	public static void main(String[] args) {
		
		int arrlength;
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("How many Numbers you want to Enter: ");
		arrlength=sc.nextInt();
		int[] arr= new int[arrlength];
		int i;
		System.out.println("Enter "+arrlength + " Numbers: ");
		for(i=0; i<arrlength; i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.print("Enter Numbers Are: ");
		for(i=0; i<arrlength; i++) {
			System.out.print(arr[i] + " ");
		}
		
		System.out.print("\nReverse Array Are: ");
			for(int j=arrlength-1; j>=0; j--) {
				System.out.print(arr[j] + " ");
				
			}
	
	}
}
