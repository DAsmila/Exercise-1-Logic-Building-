package javalab;
import java.util.Scanner;
public class Stack2 {
     public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int num = scanner.nextInt();
	        System.out.println("URK23CS1267");
	        int sum = 0;
	        num = Math.abs(num);
	        while (num > 0) {
	            sum += num % 10;
	            num = num / 10;
	        }
	        System.out.println(sum);
	    }
	}


