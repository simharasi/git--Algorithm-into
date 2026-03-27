package com.selectionSort.java;

public class Demo02 {

	public static void main(String[] args) {
		String str = "[4,5,6,7,8,9,0]";
		
		str = str.replaceAll("\\[|\\]", "");
//		str = str.replace("[", "").replace("]", "");
		String[] s = str.split(",");
		for (int i = 0; i < s.length; i++) {
			System.out.println(s[i]);
		}
		int[] arr = new int[s.length];
		for (int i = 0; i < s.length; i++) {
			arr[i] = Integer.parseInt(s[i]);
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

	}

}
