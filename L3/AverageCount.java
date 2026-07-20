package L3;
import java.util.Scanner;
public class AverageCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[10];
        int sum = 0;
        int count = 0;
        System.out.println("Enter 10 Numbers:");
        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
            sum = sum + numbers[i];
        }
        double average = (double) sum / 10;

        for (int i = 0; i < 10; i++) {
            if (numbers[i] < average) {
                count++;
            }
        }
        System.out.println("Average = " + average);
        System.out.println("Numbers less than average = " + count);
        sc.close();
    }
}