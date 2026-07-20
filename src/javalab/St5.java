package javalab;
import java.util.Scanner;
public class St5 {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        int[] ranges = new int[10];
	        System.out.println("URK23CS1267");

	        for (int i = 0; i < 30; i++) {
	            int mark = scanner.nextInt();
	            if (mark >= 0 && mark <= 100) {
	                if (mark <= 10) {
	                    ranges[0]++;
	                } else {
	                    int index = (mark - 1) / 10;
	                    if (index >= 0 && index < 10) {
	                        ranges[index]++;
	                    }
	                }
	            }
	        }
	        
	        System.out.println("0 to 10%: " + ranges[0]);
	        for (int i = 1; i < 10; i++) {
	            int lower = (i * 10) + 1;
	            int upper = (i + 1) * 10;
	            System.out.println(lower + "% to " + upper + "%: " + ranges[i]);
	        }
	    }
	}


