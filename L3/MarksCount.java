package L3;

import java.util.Scanner;

public class MarksCount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marksCount = new int[101];

        System.out.println("Enter Marks of 30 Students:");

        for (int i = 0; i < 30; i++) {

            int mark = sc.nextInt();

            if (mark >= 0 && mark <= 100) {
                marksCount[mark]++;
            }
        }

        for (int i = 0; i <= 100; i++) {

            if (marksCount[i] > 0) {
                System.out.println(i + " = " + marksCount[i]);
            }

        }
        sc.close();
    }
}