package com.inString.into;

public class Demo01 {
	public static void main(String[] args) {
		String name= "manoj";
		String name1 = " MANOJ  Kumar ";
//		
//		name = name.toUpperCase();
//		System.out.println(name);
//		
//		name = name.toLowerCase();
//		System.out.println(name);
//		
//		System.out.println(name.equals(name1));
//		System.out.println(name.equalsIgnoreCase(name1));
//		
//		
//		System.out.println(name.contains("h"));
//		
//		System.out.println(name1.trim());
		
//		System.out.println(name.replaceAll(name, name1));
		
//		
		String value = "Your Internet speed is fine";
///	System.out.println(value.replaceAll("speed", "Very Speed"));
//		String[] arr = value.split(" ");
//		for (int i = 0; i < arr.length; i++) {
//			System.out.println(arr[i]);
//		}
		
		
		char[] lettel = value.toCharArray();
		for (int i = 0; i < lettel.length; i++) {
			System.out.println(lettel[i]);
		}
	}
}
