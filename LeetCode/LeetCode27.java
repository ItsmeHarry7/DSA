package LeetCode;

import java.util.Arrays;

public class LeetCode27 {
    public static void main(String[] args) {
        int arr[] = {0,1,2,2,3,0,4,2};
        System.out.println(Arrays.toString(arr));
        int val = 2;
       int op =  removeVal(arr,val);
System.out.println(op);
        System.err.println(Arrays.toString(arr));
    }

    public static int removeVal(int [] arr, int val){
        int i = 0 , j = 0;
        while(i < arr.length){
            if(arr[i] != val){
                
                arr[j] = arr[i];
                j++;
            }
            i++;
        }
        return j;
    }
}
