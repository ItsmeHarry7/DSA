package Sorting;

import java.util.Arrays;
/*
In this sorting we have to assume the i index element is our smalled and sorted element and consider full array in to 2 sections 
like left is sorted ! and right is unsorted , with j is started from i+1 to till end of array and check if any element is found 
smaller than the current min value then assign the min = j and start assume the current smalledt element for acending. 


*/
public class SelectionSort {
    public static void main(String[] args) {
        int [] arr = {3,9,8,1,7,9,4,2,6,0};
        System.out.println("Before: " + Arrays.toString(arr));
        selectionSort(arr,arr.length);
         System.out.println("After: " + Arrays.toString(arr));
    }
    public static void selectionSort(int [] arr, int n){
        for(int i = 0; i<n-1;i++){
            int min = i;
            for(int j = i + 1; j<n;j++){
                if(arr[j]<arr[min]){  // change the < to > sort in descending order!
                    min = j;
                }
                if(i==min)continue;
                int temp = arr[min];
                arr[min] = arr[i];
                arr[i] = temp;
            }
        }
    }
}
