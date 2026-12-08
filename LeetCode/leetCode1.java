package LeetCode;

import java.util.Arrays;

public class leetCode1 {
    public static void main(String[] args) {
        int arr[]= {2,7,11,15,17};
        System.out.println(Arrays.toString(arr));
        int target = 9;
        int [] op = teoSum(arr,target);
        System.out.println(Arrays.toString(op));
    }

    public static int [] teoSum(int [] arr, int target){
        for(int i = 0; i< arr.length;i++){
            for(int j  = i+1; j< arr.length;j++){
                if((arr[i]+arr[j]) == target)return new int[]{i,j};
                
            }
        
        }
        return null;
    }
}
