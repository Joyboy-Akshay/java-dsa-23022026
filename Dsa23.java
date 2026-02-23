package com.codegnan.dsa23022026;

import java.util.Arrays;

public class Dsa23 {
	public void bubbleSort(int[] arr) {
		int count=0;
		for(int i=0;i<arr.length;i++) {
			boolean value = false;
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp = arr[j+1];
					arr[j+1]=arr[j];
					arr[j]=temp;
					value=true;
					count++;
				}
			}
			if(!value) {
				break;
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}
	public static void selectionSort(int[] arr) {
		for(int i=0;i<arr.length-1;i++) {
			int smallIndex=i;
    		for(int j=smallIndex+1;j<arr.length;j++) {
				if(arr[j]<arr[smallIndex]) {
					smallIndex=j;
				}
			}
			if(arr[smallIndex]<arr[i]) {
				int temp=arr[i];
				arr[i]=arr[smallIndex];
				arr[smallIndex]=temp;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
	
	public static void main(String[] args) {
		Dsa23 obj = new Dsa23();
		int [] arr = new int[] {20,12,34,54,1};
		//obj.bubbleSort(arr);
		selectionSort(arr);
	}
}
