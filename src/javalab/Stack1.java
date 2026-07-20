package javalab;
import java.util.Scanner;
public class Stack1 {
	 public static void main(String[] args) {
	       Scanner scanner = new Scanner(System.in);
	        int num = scanner.nextInt();
	        System.out.println("URK23CS1267");
	        if (num == 0) {
	            System.out.println("1 digits");
	            return;
	        }
	        
	        int count = 0;
	        num = Math.abs(num);
	        while (num > 0) {
	            num = num / 10;
	            count++;
	        }
	        System.out.println(count + " digits");
	    }
	}


