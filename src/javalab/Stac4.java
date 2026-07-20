package javalab;
import java.util.Scanner;
public class Stac4 {


	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");
	        int[] arr = new int[15];
	        
	        for (int i = 0; i < 15; i++) {
	            arr[i] = scanner.nextInt();
	        }
	        
	        int x = scanner.nextInt();
	        int position = -1;
	        
	        for (int i = 0; i < 15; i++) {
	            if (arr[i] == x) {
	                position = i;
	                break;
	            }
	        }
	        
	        if (position != -1) {
	            System.out.println("Position: " + position);
	        } else {
	            System.out.println("Not found");
	        }
	    }
	}


