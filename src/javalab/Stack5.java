package javalab;
import java.util.Scanner;

public class Stack5 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int num = scanner.nextInt();
	        System.out.println("URK23CS1267");
	        if (num <= 1) {
	            System.out.println("None");
	            return;
	        }
	        
	        int divisor = 2;
	        while (num % divisor != 0) {
	            divisor++;
	        }
	        System.out.println(divisor);
	    }
	}



