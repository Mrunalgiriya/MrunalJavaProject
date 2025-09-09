package com.mrunal.array.practice;

import java.util.Arrays;

public class ArrayBasic {

	public static void main(String[] args) {
		
		int arr1[]= {45, 58,78, 78, 98, 89, 12};
		int[] arr2= new int[6]; //By Default arrays Value is Zero.
		
		System.out.println("Value of Arrry1: " +Arrays.toString(arr1));
		System.out.println("Value of Arrry2: " +Arrays.toString(arr2));
		
		for(int i=0; i<arr1.length; i++) {
			System.out.println(arr1[i]);
		}
				
	}

}
