package PartA;
import java.util.Scanner;

public class SumAutoboxing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second integer: ");
        int num2 = sc.nextInt();

        Integer obj1 = num1;  // Autoboxing
        Integer obj2 = num2;

        int sum = obj1 + obj2; // Unboxing
        System.out.println("Sum = " + sum);

        sc.close();
    }
}
