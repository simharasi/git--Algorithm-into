package com.inString.into;

import java.util.Scanner;

//public class Demo02 {
//	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//		
//		String string = "HELLO";
//		
//		char[] ch = string.toCharArray();
//		
//		System.out.println(ch);
//		
//		for(int i=ch.length-1;i>=0;i--) {
//			System.out.print(ch[i]);
//		}
//	}
//}

public class ReverseWithSpaces {
    public static void main(String[] args) {
        String str = "I love programming";
        char[] arr = str.toCharArray();
        System.out.println(arr.length);
        int left = 0, right = arr.length - 1;

        while (left < right) {
            if (arr[left] == ' ') {
                left++;
            } else if (arr[right] == ' ') {
                right--;
            } else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println(new String(arr));
    }
}