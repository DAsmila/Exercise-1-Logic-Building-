package javalab;
import java.util.Scanner;
public class Stac2 {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");

	        int n = scanner.nextInt();
	        if (n == 0) return;
	        
	        int[] arr = new int[n];
	        for (int i = 0; i < n; i++) {
	            arr[i] = scanner.nextInt();
	        }
	        
	        int j = 0;
	        for (int i = 1; i < n; i++) {
	            if (arr[i] != arr[j]) {
	                j++;
	                arr[j] = arr[i];
	            }
	        }
	        
	        int[] contractedArr = new int[j + 1];
	        System.arraycopy(arr, 0, contractedArr, 0, j + 1);
	        
	        for (int num : contractedArr) {
	            System.out.print(num + " ");
	        }
	    }
	}


