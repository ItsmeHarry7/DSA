package Searching;

import java.util.*;

public class BinarySearch {
    public static void main(String[] args) {
        int [] arr = { 12,6,47,2,94,5,83,0,22,64,82,4,87,28};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println("Enter the search ele :");
        int serach = new Scanner(System.in).nextInt();
        int pos = binaryIterative(arr,serach);
        int search = 64;
        if(pos != -1){
            System.out.println(serach +" ele found at the :"+pos);
        }else System.out.println(serach + " Wlll ele not found !");
    }
    public static int binaryIterative(int [] arr,int search){
        
        int low = 0, high = arr.length-1;
        while(low <= high){
        int mid = low + (high - low)/2;
            if(arr[mid] == search){
                return mid;
            } else if(search > arr[mid]){
                low = mid+ 1;

            }else{
                high = mid - 1;
            }
        }
        return -1;
    }
}
