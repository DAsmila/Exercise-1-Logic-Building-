package javalab;
import java.util.Scanner;
public class Fullstack4 {
   public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("URK23CS1267");

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        if (num == 0) {
	            System.out.println("Zero");
	        } else if (num % 2 == 0) {
	            System.out.println("Even");
	        } else {
	            System.out.println("Odd");
	        }

	        sc.close();
	    }
	}


