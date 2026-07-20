package javalab;
import java.util.Scanner;
public class St3 {
	public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int[] arr = new int[10];
	        System.out.println("URK23CS1267");

	        for (int i = 0; i < 10; i++) {
	            arr[i] = scanner.nextInt();
	        }
	        
	        for (int i = 0; i < 5; i++) {
	            int temp = arr[i];
	            arr[i] = arr[9 - i];
	            arr[9 - i] = temp;
	        }
	        
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}


