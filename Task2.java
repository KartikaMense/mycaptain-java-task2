import java.util.Scanner;
import java.util.Arrays;

public class Task2 {

    // Method to display array
    public static void displayArray(int[] arr) {
        System.out.println("Array elements: " + Arrays.toString(arr));
    }

    // Method to sort array
    public static void sortArray(int[] arr) {
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));
    }

    // Method to find max and min
    public static void findMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        for (int num : arr) {
            if (num < min) min = num;
            if (num > max) max = num;
        }

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        displayArray(numbers);
        sortArray(numbers);
        findMinMax(numbers);

        sc.close();
    }
}
