package LeetCode;

import java.util.Arrays;

public class LeetCode26 {
    public static void main(String[] args) {
        int [] arr = {0,0,1,1,2,2,2,3,4,4,5,5,5,6,6,7,7,8,8};
        System.out.println(Arrays.toString(arr));
        int op = removeDuplicates(arr);
        System.out.println(op);
        System.out.println(Arrays.toString(arr));

    }
    public static int removeDuplicates(int [] arr){
        int i = 1,j = 0;
        while (i< arr.length){
            if(arr[i] != arr[j]){
                j++;
                arr[j] = arr[i];
            }
            i++;
        }
        return j+1;
    }
}
