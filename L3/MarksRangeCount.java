package L3;

import java.util.Scanner;

public class MarksRangeCount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] range = new int[10];

        System.out.println("Enter Marks of 30 Students:");

        for (int i = 0; i < 30; i++) {

            int mark = sc.nextInt();

            if (mark == 100)
                range[9]++;
            else
                range[mark / 10]++;
        }

        for (int i = 0; i < 10; i++) {

            int start = i * 10;
            int end = (i == 9) ? 100 : start + 9;

            System.out.println(start + "-" + end + " = " + range[i]);
        }

        sc.close();
    }
}