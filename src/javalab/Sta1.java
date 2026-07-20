package javalab;
import java.util.Scanner;
public class Sta1 {

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        String str = scanner.nextLine();
	        System.out.println("URK23CS1267");

	        String reversed = "";
	        for (int i = str.length() - 1; i >= 0; i--) {
	            reversed += str.charAt(i);
	        }
	        System.out.println(reversed);
	        scanner.close();
	    }
	}


