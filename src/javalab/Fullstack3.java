package javalab;
import java.util.Scanner;
public class Fullstack3 {

	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("URK23CS1267");
	        

	        int positive = 0;
	        int negative = 0;

	        for (int i = 1; i <= 5; i++) {
	            System.out.print("Enter number " + i + ": ");
	            int num = sc.nextInt();

	            if (num >= 0) {
	                positive++;
	            } else {
	                negative++;
	            }
	        }

	        System.out.println("Positive Numbers = " + positive);
	        System.out.println("Negative Numbers = " + negative);

	        sc.close();
	    }
	}

