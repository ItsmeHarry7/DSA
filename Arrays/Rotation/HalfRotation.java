package Arrays.Rotation;

import java.util.Arrays;

public class HalfRotation {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(arr));
        halfrotation(arr);
                System.out.println(Arrays.toString(arr));

    }
    public static void halfrotation(int [] arr){
        int i = 0, j = arr.length/2,p = j+1,q = arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        while(p<q){
            int temp = arr[p];
            arr[p] = arr[q];
            arr[q] = temp;
            p++;
            q--;
        }
    }
}
