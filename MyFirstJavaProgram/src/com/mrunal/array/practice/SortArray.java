package com.mrunal.array.practice;

import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) {
	
		int arr[]= {45,56,85,95,26,65};
		
		System.out.println("Array Values Are: " +Arrays.toString(arr));
		
		int temp=0;
		
		for(int i=1; i<6; i++){
			
			for(int j=0; j<5; j++) {
				
				if(arr[j]>arr[i]) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					
				}
				
						}
			
		}
		System.out.println("After sort Array: " +Arrays.toString(arr));
	}

}
