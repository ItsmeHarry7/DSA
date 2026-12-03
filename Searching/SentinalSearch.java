package Searching;

import java.util.Arrays;

public class SentinalSearch {
    public static void main(String[] args) {
        int[] arr = new int[10];
        for (int i = 1; i <= arr.length - 1; i++) {
            arr[i] = i;
        }
        System.out.println(Arrays.toString(arr));
        int search = 71;

        // int pos = sentinalIterative(arr, search);
        int pos = sentinalRecursive(arr, search, 0);
        System.out.println((pos != -1) ? search + " is found at : " + pos : search + " not found ");
    }

    public static int sentinalIterative(int[] arr, int search) {
        int temp = arr[arr.length - 1];
        arr[arr.length - 1] = search;
        int i = 0;
        while (arr[i] != search) {
            i++;
        }
        arr[arr.length - 1] = temp;
        if (i < arr.length - 1 || arr[i] == search) {
            return i;
        }
        return -1;
    }

    public static int sentinalRecursive(int arr[], int search, int i) {
     if(arr.length == 0) return -1;
        int temp = arr[arr.length - 1];
        arr[arr.length-1] = search;

            if (arr[i] != search) {
            i = sentinalRecursive(arr, search, i + 1);
        }
        arr[arr.length - 1] = temp;
        if (i != -1 && (i < arr.length - 1 || arr[i] == search)){
            return i;
        }

        return -1;
    }
}
