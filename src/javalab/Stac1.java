package javalab;
import java.util.Scanner;

public class Stac1 {
	
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");

	        int[] arr = new int[10];
	        for (int i = 0; i < 10; i++) {
	            arr[i] = scanner.nextInt();
	        }
	        for (int i = 0; i < arr.length - 1; i++) {
	            for (int j = 0; j < arr.length - 1 - i; j++) {
	                if (arr[j] < arr[j + 1]) {
	                    int temp = arr[j];
	                    arr[j] = arr[j + 1];
	                    arr[j + 1] = temp;
	                }
	            }
	        }
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        scanner.close();
	    }
	}


