package com.selectionSort.java;

public class Demo01 {

	public static void main(String[] args) {
		
		int[] arr = {3,5,6,2,7};
		
		int n = arr.length;
		
		SelectionSort(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	private static void SelectionSort(int[] arr) {
		int n1 = arr.length;
		
		for (int i = 0; i < arr.length-1; i++) {
			int min = i;
			for (int j = i+1; j < arr.length; j++) {
				if(arr[j] < arr[min]) {
					min = j;
				}
			}
			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
		}
	}

}
