package Searching;

import java.util.*;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 12, 6, 47, 2, 94, 5, 83, 0, 22, 64, 82, 4, 87, 28 };
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println("Enter the search ele :");
        Scanner sc = new Scanner(System.in);
        int serach = sc.nextInt();
        
        
       //int pos = binaryIterative(arr, serach); // calling the iterative function
        int pos = binaryRecursive(arr, serach,0,arr.length-1); //calling the recursive function


        if (pos != -1) {
            System.out.println(serach + " ele found at the :" + pos);
        } else
            System.out.println(serach + " ele not found !");

            sc.close();
    }
    public static int binaryIterative(int[] arr, int search) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            // Finding mid formula (secure) Mid = low + (high - low) / 2
            int mid = low + (high - low) / 2;
            if (arr[mid] == search) {
                return mid;
            } else if (search > arr[mid]) {
                low = mid + 1;

            } else {
                high = mid - 1;
            }
        }
        return -1;
    }


// Binary Searching With the recursive method! 
    public static int binaryRecursive(int arr[] , int search,int low, int high){
       if(low > high) return -1;  //Base condition!
        int mid = low + (high-low)/2; //mid formula
        if(arr[mid]==search) return mid;
        else if(search > arr[mid]){
          return  binaryRecursive(arr, search, (mid+1), high);
        }else {
          return   binaryRecursive(arr, search, low, (mid - 1));
        }
    
    }
}
