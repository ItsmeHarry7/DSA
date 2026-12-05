package Sorting;

import java.util.Arrays;
/*
The insertion sort have 2 pointers where i strats from 1 and j stars from i-1 initially we have to assign the arr[i] to key and which
going to comapre with the j - 1 value till j at 0 inex and shiftingnthe elements t right side till corrext and goest in to -1 index then if its small then 

*/
public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = { 3, 9, 8, 1, 7, 9, 4, 2, 6, 0 };
        System.out.println("Before: " + Arrays.toString(arr));
        insertionSorrt(arr, arr.length);
        System.out.println("After: " + Arrays.toString(arr));
    }

    public static void insertionSorrt(int[] arr, int n) {
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            System.out.println(i + " : " + Arrays.toString(arr));
        }
    }
}
