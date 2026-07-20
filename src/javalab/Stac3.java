package javalab;
import java.util.Scanner;
public class Stac3 {
	

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");
	        int[] arr = new int[25];
	        
	        for (int i = 0; i < 25; i++) {
	            arr[i] = scanner.nextInt();
	        }
	        
	        int max = arr[0];
	        int firstPos = 0;
	        int lastPos = 0;
	        
	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] > max) {
	                max = arr[i];
	                firstPos = i;
	                lastPos = i;
	            } else if (arr[i] == max) {
	                lastPos = i;
	            }
	        }
	        
	        System.out.println("Max: " + max);
	        System.out.println("First position: " + firstPos);
	        System.out.println("Last position: " + lastPos);
	    }
	}

