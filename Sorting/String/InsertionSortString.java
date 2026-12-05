package Sorting.String;

import java.util.Arrays;

public class InsertionSortString {
    public static void main(String[] args) {
        String[] arr = { "Harish", "shri", "Zoya", "Ram", "ayan", "Pratik", "Joy" };
        System.out.println("Before : " + Arrays.toString(arr));
        sortbyName(arr, arr.length);
        System.out.println("After : " + Arrays.toString(arr));

    }

    public static void sortbyName(String[] arr, int n) {
        for (int i = 1; i < n; i++) {
            String key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareToIgnoreCase(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;

        }
    }
}
