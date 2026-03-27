package com.bubblesort.java;

public class Demo01 {
	public static void main(String[] args) {
		int[] arr = {10,30,20,50,60};
		bubble(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	private static void bubble(int[] arr) {
		boolean sawp = false;
		for (int i = 0; i < arr.length-1; i++) {
			for (int j = 0; j < arr.length-i-1; j++) {
				if (arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					sawp = true;
				}
			}
			if(!sawp) {
				break;
			}
		}
		
	}
}
