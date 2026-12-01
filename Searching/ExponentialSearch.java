package Searching;

import java.util.Arrays;
/*  The is one of the type of the Searching tech where we divide he array in 
    the 2^2 like 1 - 2 -4 -8 -16 -32 -64 - 128.... and then the  find the ele
    is low or high after add the binary searching algo
    
*/
public class ExponentialSearch {
    public static void main(String[] args) {
        int arr[] = new int[20];
        for(int i = 1; i< arr.length;i++) arr[i] = i+1;

        System.out.println(Arrays.toString(arr));
        int key = 12;
        int pos = exponentialIteative(arr,key);
        if(pos != -1) {
            System.out.println(key + " found at : "+pos);
        }
            else {
                System.out.println(key + " not found");
    }
    }
    public static int exponentialIteative(int [] arr, int key){
        if(arr[0]== key) return 0;
        int i = 1;
        while (i < arr.length && arr[i] < key){
            i *= 2;
        }
        return binarySearch(arr, key, i/2, Math.min(i,arr.length));
    }

    public static int binarySearch(int [] arr, int key, int low, int high){
        while (low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid]==key) return mid;
            else if(key < arr[mid]) {
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return -1;
    }
    
}

