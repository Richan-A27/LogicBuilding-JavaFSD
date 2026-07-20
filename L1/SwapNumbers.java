package L1;

import java.util.Scanner;

public class SwapNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter X: ");
        int x = sc.nextInt();

        System.out.print("Enter Y: ");
        int y = sc.nextInt();

        int temp;

        temp = y;
        y = x;
        x = temp;

        System.out.println("After Swapping:");
        System.out.println("X = " + x);
        System.out.println("Y = " + y);

        sc.close();
    }
}