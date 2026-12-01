package Searching;

import java.util.*;

/*
The ternary search is one of the type of searching technique ,where we have the 
2 mids as mid1 and mid2 for mid1 = low + (high - low)/3 & mid2 = high - (high - low)/3
and have the condition to check or find the current element with the search element
*/
public class TernarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[20];
        for (int i = 1; i <= arr.length; i++) {
            arr[i - 1] = i;
        }

        System.out.println(Arrays.toString(arr));
        System.out.println("Enter the element :");
        int search = sc.nextInt();
        // int pos = ternaryIerative(arr, search); // Iterative method
        int pos = ternaryRecursive(arr, search, 0, arr.length - 1);
        if (pos != -1)
            System.out.println(search + " Found  at : " + pos);
        else
            System.out.println(search + " Element not found !");
        sc.close();
    }

    public static int ternaryIerative(int[] arr, int search) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid1 = low + (high - low) / 3;
            int mid2 = high - (high - low) / 3;

            if (arr[mid1] == search)
                return mid1;
            else if (arr[mid2] == search)
                return mid2;
            else if (search < arr[mid1])
                high = mid1 - 1;
            else if (search > arr[mid2])
                low = mid2 + 1;
            else {
                low = mid1 + 1;
                high = mid2 - 1;
            }
        }
        return -1;
    }

    // Through the recursive way
    public static int ternaryRecursive(int[] arr, int search, int low, int high) {
        if (low > high)
            return -1;
        int mid1 = low + (high - low) / 3;
        int mid2 = high - (high - low) / 3;
        if (search == arr[mid1])
            return mid1;
        if (search == arr[mid2])
            return mid2;
        if (search < arr[mid1])
            return ternaryRecursive(arr, search, low, mid1 - 1);
        else if (search > arr[mid2])
            return ternaryRecursive(arr, search, mid1 + 1, high);
        else
            return ternaryRecursive(arr, search, mid1 + 1, mid2 - 1);

    }
}

/*
 * p s i tr9 (int arr, int search, int low, int high)
 * if(low > high) return -1;
 * int mid1 = low + (high - low )/3
 * int mid2 = high - (high - loq)/3
 * if02
 * 
 * 
 * 
 * 
 
 
 

( arr [ mid ] == )
 * 
 */