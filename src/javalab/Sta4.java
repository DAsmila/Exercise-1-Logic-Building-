package javalab;
	import java.util.Scanner;
	import java.util.LinkedHashMap;
	import java.util.Map;
	public class Sta4 {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.println("URK23CS1267");

	        String str = scanner.nextLine();
	        Map<Character, Integer> counts = new LinkedHashMap<>();
	        for (int i = 0; i < str.length(); i++) {
	            char c = str.charAt(i);
	            counts.put(c, counts.getOrDefault(c, 0) + 1);
	        }
	        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
	            System.out.println(entry.getKey() + " - " + entry.getValue());
	        }
	        scanner.close();
	    }
	}

