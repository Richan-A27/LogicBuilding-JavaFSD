package LC5;

public class MergeSortedArrays {

    public static void main(String[] args) {

        int[] array1 = {15, 18, 42, 51};
        int[] array2 = {8, 11, 16, 17, 44, 58, 71, 74};

        int[] array3 = new int[array1.length + array2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare elements of both arrays
        while (i < array1.length && j < array2.length) {

            if (array1[i] < array2[j]) {

                array3[k] = array1[i];
                i++;
                k++;

            } else if (array1[i] > array2[j]) {

                array3[k] = array2[j];
                j++;
                k++;

            } else {

                // If both elements are equal, copy both
                array3[k] = array1[i];
                k++;

                array3[k] = array2[j];
                k++;

                i++;
                j++;
            }
        }

        // Copy remaining elements of array1
        while (i < array1.length) {

            array3[k] = array1[i];
            i++;
            k++;
        }

        // Copy remaining elements of array2
        while (j < array2.length) {

            array3[k] = array2[j];
            j++;
            k++;
        }

        System.out.println("Merged Sorted Array:");

        for (i = 0; i < array3.length; i++) {
            System.out.print(array3[i] + " ");
        }
    }
}