package helloworld;

import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World");
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so: "); int n = sc.nextInt();
        System.out.println("Ban vua nhap so: " + n);
    }
    
    
}
