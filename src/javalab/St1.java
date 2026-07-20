package javalab;
import java.util.Scanner;
public class St1 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");
	        int[] arr = new int[10];
	        int sum = 0;
	        
	        for (int i = 0; i < 10; i++) {
	            arr[i] = scanner.nextInt();
	            sum += arr[i];
	        }
	        
	        System.out.println("Sum: " + sum);
	    }
	}


