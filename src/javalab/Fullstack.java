package javalab;

import java.util.Scanner;

public class Fullstack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("URK23CS1267");
        System.out.print("Enter a: ");
        int a = sc.nextInt();

        System.out.print("Enter b: ");
        int b = sc.nextInt();

        System.out.print("Enter c: ");
        int c = sc.nextInt();

        int temp = a;
        a = c;
        c = b;
        b = temp;
        
        System.out.println("After Rotation:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);

        sc.close();
    }
}
