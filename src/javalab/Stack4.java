package javalab;
import java.util.Scanner;
public class Stack4 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        String binaryStr = scanner.next();
	        System.out.println("URK23CS1267");
	        int decimalVal = 0;
	        int base = 1;
	        
	        for (int i = binaryStr.length() - 1; i >= 0; i--) {
	            if (binaryStr.charAt(i) == '1') {
	                decimalVal += base;
	            }
	            base = base * 2;
	        }
	        System.out.println(decimalVal);
	    }
	}



