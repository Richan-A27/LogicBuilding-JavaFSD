package L1;

import java.util.Scanner;

public class SumThreeNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        System.out.print("Enter Third Number: ");
        int c = sc.nextInt();

        int sum = a + b + c;

        System.out.println("Sum = " + sum);

        sc.close();
    }
}