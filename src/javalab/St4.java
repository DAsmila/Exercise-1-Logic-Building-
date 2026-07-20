package javalab;
import java.util.Scanner;
public class St4 {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int[] marksCount = new int[101];
	        System.out.println("URK23CS1267");

	        for (int i = 0; i < 30; i++) {
	            int mark = scanner.nextInt();
	            if (mark >= 0 && mark <= 100) {
	                marksCount[mark]++;
	            }
	        }
	        
	        for (int i = 0; i <= 100; i++) {
	            System.out.println("Count of students who scored " + i + ": " + marksCount[i]);
	        }
	    }
	}


