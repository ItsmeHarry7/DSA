package Searching.Tasks;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int arr [] = new int[20];
        for(int i = 0 ; i < arr.length;i++){
            arr[i] = i+1;
        }
        int key = 14;
        System.out.println(Arrays.toString(arr));
        int pos = binaryIterative(arr,key);
    }

    public static int binaryIterative(int [] arr, int key){
        int low = 0, high = arr.length-1;
        while (low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] == key) return mid;
            
        }
    return -1;
    }
}
