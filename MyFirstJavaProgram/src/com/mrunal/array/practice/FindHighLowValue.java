package com.mrunal.array.practice;
import java.util.Arrays;
public class FindHighLowValue {

	public static void main(String[] args) {
		
		int arr[]= {45,74,15,24,65,79,15,97,06,35};
		int i;
		int lowValue= arr[0];
		int highValue= arr[0];
		
		System.out.println("Array Elements: " +Arrays.toString(arr));
		
		for(i=0; i<arr.length; i++) {
			if(lowValue>arr[i]) {
				lowValue=arr[i];
			}
		}
		System.out.println("Lowest Array Value: " + lowValue);
		
		for(i=0; i<arr.length; i++) {
			if(highValue<arr[i]) {
				highValue=arr[i];
			}
		}
		System.out.println("Highest Array Value: " + highValue);
	}

}
