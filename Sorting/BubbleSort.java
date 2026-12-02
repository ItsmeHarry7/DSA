package Sorting;

import java.util.Arrays;

/*
bubble sort is type of sorting with O(n2) which is not mostly used !to sort the elements from descending order! 
Highest element shifted to right! and low to left! viceversa for low last and high first
*/
public class BubbleSort {
    public static void main(String[] args) {
        int [] arr ={ 2,4,5,9,1,7,3,8,0};
        System.out.println("Before :" +Arrays.toString(arr));
       //bubbleSort(arr,arr.length);
        bubbleSordDesc(arr,arr.length);
        System.out.println("After :" +Arrays.toString(arr));
    }
    public static void bubbleSort(int [] arr,int n){
        for(int i = 0; i< n-1;i++){
            for(int j = 0; j < n - 1 -i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]= temp;
                }
            }
        }
    }

    //Desc
    public static void bubbleSordDesc(int [] arr, int n){
        for(int i = 0 ; i < n-1;i++){
            for(int j = 0 ; j< n - 1 -i; j++){
                if(arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
                }
        }
    }
}
