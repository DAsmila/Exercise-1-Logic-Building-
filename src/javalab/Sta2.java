package javalab;
import java.util.Scanner;
public class Sta2 {
		    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        String str = scanner.nextLine();
	        System.out.println("URK23CS1267");

	        String modified = "";
	        boolean hasVowels = false;
	        String vowels = "aeiouAEIOU";
	        for (int i = 0; i < str.length(); i++) {
	            char c = str.charAt(i);
	            if (vowels.indexOf(c) != -1) {
	                modified += 'z';
	                hasVowels = true;
	            } else {
	                modified += c;
	            }
	        }
	        if (hasVowels) {
	            System.out.println(modified);
	        } else {
	            System.out.println(str + " No vowels present");
	        }
	        scanner.close();
	    }
	}

