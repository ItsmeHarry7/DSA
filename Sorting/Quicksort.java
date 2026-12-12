package Sorting;

import java.util.Arrays;

public class Quicksort {
    public static void main(String[] args) {
        int arr[] = {8,2,1,9,3,7,4,0,5,6};
        // int arr[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(Arrays.toString(arr));
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    public static void quickSort(int []arr, int low,int high){
        if(low < high){
        int pivoteIndex = partition(arr,low,high);{
            quickSort(arr, low, pivoteIndex-1);
            quickSort(arr, pivoteIndex+1, high);
        }    
        }
    }

    private static int partition(int[] arr, int low, int high) {
       int pivot = arr[high];
       int i = low-1;
       for(int j = low; j<high;j++){
        if(arr[j] <pivot){
            i++;
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
       }
       int temp = arr[high];
       arr[high] = arr[i+1];
       arr[i + 1] = temp;
       return i + 1;
    }
}
