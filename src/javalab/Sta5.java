package javalab;

	import java.util.Scanner;
	public class Sta5 {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");

	        String string1 = scanner.nextLine();
	        String string2 = scanner.nextLine();
	        String reversed2 = "";
	        for (int i = string2.length() - 1; i >= 0; i--) {
	            reversed2 += string2.charAt(i);
	        }
	        String string3 = string1 + reversed2;
	        System.out.println(string3);
	        scanner.close();
	    }
	}


