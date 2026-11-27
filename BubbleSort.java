/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bubblesort;

import java.util.Arrays;
import java.util.Random;

/**
 *
 * @author rahmamohamed
 */
public class BubbleSort {
    
    // =========================================
    // METHOD 1: ORIGINAL BUBBLE SORT
    // =========================================

    public static long[] bubbleSort(int[] arr) {

        long comparisons = 0;
        long swaps = 0;

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                comparisons++;

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                }
            }
        }

        long totalOperations = comparisons + swaps;

        return new long[]{comparisons, swaps, totalOperations};
    }

    // =========================================
    // METHOD 2: MODIFIED BUBBLE SORT
    // =========================================

    public static long[] modifiedBubbleSort(int[] arr) {

        long comparisons = 0;
        long swaps = 0;

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                comparisons++;

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                    swapped = true;
                }
            }
            
            if (swapped == false) {
                break;
            }
        }

        long totalOperations = comparisons + swaps;

        return new long[]{comparisons, swaps, totalOperations};
    }

    // =========================================
    // METHOD 3: GENERATE RANDOM ARRAY
    // =========================================

    public static int[] generateRandomArray(int n) {

        int[] arr = new int[n];

        Random random = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(100000);
        }

        return arr;
    }

    // =========================================
    // METHOD 4: TEST BOTH ALGORITHMS
    // =========================================

    public static void testAlgorithms(int n) {

        int[] originalArray = generateRandomArray(n);

        // Make two identical copies
        int[] arr1 = Arrays.copyOf(originalArray, n);
        int[] arr2 = Arrays.copyOf(originalArray, n);


        // Original Bubble Sort
        long start1 = System.nanoTime();

        long[] result1 = bubbleSort(arr1);

        long end1 = System.nanoTime();

        double time1 = (end1 - start1) / 1000000.0;


        // Modified Bubble Sort
        long start2 = System.nanoTime();

        long[] result2 = modifiedBubbleSort(arr2);

        long end2 = System.nanoTime();

        double time2 = (end2 - start2) / 1000000.0;


        // Check that both arrays are sorted
        boolean correct1 = isSorted(arr1);
        boolean correct2 = isSorted(arr2);


        // Print results
        System.out.printf("%-12d %-15.3f %-15d %-15.3f %-15d%n",
                n, time1, result1[2], time2, result2[2]);

        if (!correct1 || !correct2) {
            System.out.println("Sorting Error!");
        }
    }

    // =========================================
    // METHOD 5: CHECK IF ARRAY IS SORTED
    // =========================================

    public static boolean isSorted(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }

        return true;
    }

    // =========================================
    // METHOD 6: TEST BEST CASE
    // =========================================

    public static void testBestCase(int n) {

        int[] arr = new int[n];

        // Create an already sorted array
        for (int i = 0; i < n; i++) {
            arr[i] = i;
        }

        long[] result = modifiedBubbleSort(arr);

        System.out.println("\nBEST CASE");
        System.out.println("Array Size: " + n);
        System.out.println("Comparisons: " + result[0]);
        System.out.println("Swaps: " + result[1]);
        System.out.println("Total Operations: " + result[2]);
        System.out.println("Sorted: " + isSorted(arr));
    }

    // =========================================
    // MAIN METHOD
    // =========================================

    public static void main(String[] args) {

        // Array sizes for testing
        int[] sizes = {1000, 5000, 10000};

        System.out.printf("%-12s %-15s %-15s %-15s %-15s%n",
                "Array Size", "Original Time", "Original Ops",
                "Modified Time", "Modified Ops");

        System.out.println("--------------------------------------------------------------------------");

        for (int n : sizes) {
            testAlgorithms(n);
        }

        testBestCase(1000);
        testBestCase(5000);
        testBestCase(10000);

    }
}


