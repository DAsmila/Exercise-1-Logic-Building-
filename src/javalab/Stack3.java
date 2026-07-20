package javalab;
import java.util.Scanner;
public class Stack3 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int decimalNum = scanner.nextInt();
	        System.out.println("URK23CS1267");
	        if (decimalNum == 0) {
	            System.out.println("0");
	            return;
	        }
	        
	        String binaryStr = "";
	        while (decimalNum > 0) {
	            binaryStr = (decimalNum % 2) + binaryStr;
	            decimalNum = decimalNum / 2;
	        }
	        System.out.println(binaryStr);
	    }
	}


