package Arrays.Task1;

import java.util.Arrays;

public class NthSmallestEle {
    public static void main(String[] args) {
        int [] arr = new int[10];
        for(int i = 0; i<arr.length;i++){
             arr[i] = (int)(Math.random()*100);
        }
        System.out.println(Arrays.toString(arr));
        int nth = 4;
        int smallest = Integer.MAX_VALUE , smallest2 = smallest;
        for(int i = 0; i< nth;i++){
            if(arr[i]< smallest){
                smallest2 = smallest;
                smallest = arr[i];
            }else if(arr[i] < smallest2 && smallest2 != arr[i]){
                smallest2 = arr[i];
            }
        }
        System.out.println(smallest);
        System.out.println(smallest2);
    }
}
