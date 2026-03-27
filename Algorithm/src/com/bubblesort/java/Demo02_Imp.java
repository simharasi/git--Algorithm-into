package com.bubblesort.java;
import java.util.Scanner;

public class Demo02_Imp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine().trim();
        String s2 = sc.nextLine().trim();

        // Remove brackets
        s1 = s1.replaceAll("\\[|\\]", "");
        s2 = s2.replaceAll("\\[|\\]", "");

        // Split by comma
        String[] str1 = s1.split(",");
        String[] str2 = s2.split(",");

        // Create combined array
        int[] arr = new int[str1.length + str2.length];

        int j = 0;

        // Add first array
        for (int i = 0; i < str1.length; i++) {
            arr[j++] = Integer.parseInt(str1[i].trim());
        }

        // Add second array
        for (int i = 0; i < str2.length; i++) {
            arr[j++] = Integer.parseInt(str2[i].trim());
        }

        // Sort array
        bubbleSort(arr);

        // Print result
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}