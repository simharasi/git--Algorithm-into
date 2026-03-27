package com.packages.insertions.java;

import java.util.Scanner;

public class Demo02 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		String s = scanner.nextLine().trim();
		
		s = s.replaceAll("\\[|\\]", "");
		System.out.println(s);
		System.out.println("--------------StringElement-------------");
		String[] str = s.split(",");
		for (int i = 0; i < str.length; i++) {
			System.out.println(str[i]);
		}
		
		int[] arr = new int[str.length];
		
		for (int i = 0; i < arr.length; i++) {
			arr[i] = Integer.parseInt(str[i]);
		}
		
		System.out.println("--------------IntegerElement------------");
		
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		
		
		Method(arr);
		
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		scanner.close();

	}

	private static void Method(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			int key = arr[i];
			int j = i-1;
			while(j>=0 && arr[j] < key) {
				arr[j+1] = arr[j];
				j--;
			}
			arr[j+1] = key;
		}
		
	}

}


/*Output
300,100,500,400,200
--------------StringElement-------------
300
100
500
400
200
--------------IntegerElement------------
300
100
500
400
200
*/