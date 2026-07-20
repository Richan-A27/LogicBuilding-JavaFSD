package LC5;

public class BubbleSort {

    public static void main(String[] args) {

        int[] array = {25, 10, 35, 5, 2};

        int temp;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4 - i; j++) {

                if (array[j] > array[j + 1]) {

                    temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Array:");

        for (int i = 0; i < 5; i++) {
            System.out.print(array[i] + " ");
        }
    }
}